libraryDependencies ++=
  Seq("software.amazon.awssdk" % "s3" % "2.60.1", "software.amazon.awssdk" % "sts" % "2.60.3")

Compile / mainClass := Some("com.advancedtelematic.tuf.reposerver.Boot")

fork := true
