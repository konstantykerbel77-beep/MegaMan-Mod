# Local import of user-provided recordings. Requires ffmpeg on PATH.
from pathlib import Path
import subprocess,sys
source=Path(sys.argv[1]) if len(sys.argv)>1 else Path('.')
target=Path(__file__).resolve().parent/'src/main/resources/assets/megaman/sounds'
files={'13 - Explosion.wav':'explosion','14 - SuperArm.wav':'super_arm','16 - ThunderBeam.wav':'thunder_beam','18 - RollingCutter.wav':'rolling_cutter','20 - IceSlasher.wav':'ice_slasher','22 - FireStorm1.wav':'fire_storm','23 - FireStorm2.wav':'fire_shield','24 - EnergyFill.wav':'energy_fill','09 - EnemyDamage.wav':'enemy_damage','MegaBuster.wav':'mega_buster','Charge.wav':'charge','ChargedShot.wav':'charged_shot','MagnetBeam.wav':'magnet_beam'}
for name,key in files.items():
 p=source/name
 if p.exists():subprocess.run(['ffmpeg','-y','-i',str(p),'-ac','1','-c:a','libvorbis',str(target/(key+'.ogg'))],check=True)
 else:print('Missing:',p)

if (source/"13 - Explosion.wav").exists():
 import shutil
 shutil.copyfile(target/"explosion.ogg",target/"hyper_bomb.ogg")
