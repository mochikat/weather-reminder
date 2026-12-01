# weather-reminder
* prepares you for the weather of the day by sending a reminder notification to your mobile device.
* Works on Linux, macOS, and WSL
### Setup
1. Have a JDK installed
2. clone this repo into your environment using git clone
3. make sure you are in src and run: mkdir -p target/classes, then java -d target/classes src/*.java to compile the program
4. Download the ntfy app on your mobile device. Create a topic and subscribe to it
5. Run the program at least once to make sure all files exist
   * to run the program manually: java -cp /absolute/path/target/classes Main
7. in config.properties, replace YOUR_TOPIC with your own topic (see below)
8. set up a cron job: crontab -e to create a new cron job
9. Example: 0 9 * * * /home/user/your-folder/weather-reminder/run.sh runs the program once a day at 9 AM
* .weather-reminder is a hidden folder created in your home directory that includes:
  * weather.log: stores messages with a timestamp
  * to print contents of the log: cat ~/.weather-reminder/weather.log
  * config.properties: edit this with your custom topic used to send notifications using vim or nano.
  * a good topic is hard to guess, like a password. Example: meow-1nTr89O
### Limitations
* Windows users: no bash or cron. You will have to create a task yourself using Task Scheduler.
* cron only works while WSL is running. Start it manually with: sudo service cron start
* When Mac is asleep, tasks won't run
* You may be rate limited by ntfy when using a public network. Try using a hotspot.
### Future plans
* Reduce limitations
* Add custom temperature conditions
* Read average temperatures and chance of rain
