libraryDependencies ++=
  Seq("software.amazon.awssdk" % "s3" % "2.60.3", "software.amazon.awssdk" % "sts" % "2.60.4")

Compile / mainClass := Some("com.advancedtelematic.tuf.reposerver.Boot")

fork := true
