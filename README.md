# weather-reminder
*  prepares you for the weather of the day by sending a reminder notification to your mobile device.
* Works on Linux, macOS, and WSL
### Setup
* Have Java 17 or newer installed
* clone this repo into your environment using git clone
* Download the ntfy app on your mobile device
* Run the program at least once to make sure all files exist
* .weather-reminder is a hidden folder created in your home directory that includes:
*   weather.log: stores messages with a timestamp
*   config.propterties: you edit this with your custom topic used to send notifications.
*   a good topic is hard to guess, like a password. Example: weather-k8eVB1
* to print contents of the log: cat ~/.weather-reminder/weather.log
* edit config.properties using vim or nano.
* crontab -e to create a new cron job
* Example: 0 9 * * * /home/<user>/<your-folder>/weather-reminder/run.sh runs the program once a day at 9 AM
* to run the program manually: java -cp /absolute/path/target/classes Main
### Limitations
* Windows users: no bash or cron. You will have to create a task yourself using Task Scheduler.
* cron only works while WSL is running. Start it manually with: sudo service cron start
* When Mac is asleep, tasks won't run
### Future plans
* Reduce limitations
* Add custom temperature conditions
* Read average temperatures and chance of rain
