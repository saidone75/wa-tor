(ns build
  (:require [clojure.tools.build.api :as b]))

(def ^:private staging-dir "target/assembly")
(def ^:private site-dir (str staging-dir "/htdocs"))
(def ^:private archive "target/wa-tor-1.5-SNAPSHOT-archive.tgz")

(defn clean
  "Remove generated files under target."
  [_]
  (b/delete {:path "target"}))

(defn- run-command! [command]
  (let [{:keys [exit]} (b/process {:command-args command})]
    (when-not (zero? exit)
      (throw (ex-info "Build command failed" {:command command :exit exit})))))

(defn package
  "Compile the production JavaScript and package the static site."
  [_]
  (b/delete {:path archive})
  (b/delete {:path staging-dir})
  (b/copy-dir {:src-dirs ["resources/public"]
               :target-dir site-dir
               :include "*"})
  (let [options {:optimizations :advanced
                 :output-dir "target/cljs-prod"
                 :output-to (str site-dir "/wa-tor.js")}]
    (run-command! ["clojure" "-M" "-m" "cljs.main" "-co" (pr-str options) "-c" "wa-tor.core"]))
  (run-command! ["tar" "-czf" archive "-C" staging-dir "htdocs"])
  (println "Created" archive))
