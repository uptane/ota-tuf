libraryDependencies ++=
  Seq("software.amazon.awssdk" % "s3" % "2.61.8", "software.amazon.awssdk" % "sts" % "2.61.10")

Compile / mainClass := Some("com.advancedtelematic.tuf.reposerver.Boot")

fork := true
