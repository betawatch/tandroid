// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zl7 extends iz6 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // iz6
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null) {
                    MediaController.z().k0(a77Var, (j / 1000) / ((float) a77Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                ppf.v.b("onSeekTo %d", Long.valueOf(j));
                kd9 kd9Var = ((ppf) obj).n;
                if (kd9Var != null) {
                    kd9Var.q(new xy6(j));
                    break;
                }
                break;
        }
    }

    @Override // iz6
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                qia.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null) {
                    musicPlayerService.a(a77Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // iz6
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!qia.J0) {
                        MediaController.z().n0(2);
                    }
                } else if (qia.J0) {
                    MediaController.z().n0(0);
                }
                wz6 wz6Var = MusicPlayerService.w;
                if (wz6Var != null) {
                    wz6Var.s0(qia.J0 ? 1 : 0);
                }
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null) {
                    musicPlayerService.a(a77Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // iz6
    public final void S() {
        switch (this.g) {
            case 0:
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null && a77Var.I3()) {
                    MediaController.z().X(false);
                    break;
                }
                break;
            default:
                ppf.v.b("onSkipToNext", new Object[0]);
                kd9 kd9Var = ((ppf) this.h).n;
                if (kd9Var != null) {
                    r0f.e("Must be called from the main thread.");
                    if (!kd9Var.w()) {
                        kd9.t();
                        break;
                    } else {
                        kd9.x(new ffd(kd9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // iz6
    public final void V() {
        switch (this.g) {
            case 0:
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null && a77Var.I3()) {
                    MediaController.z().Y();
                    break;
                }
                break;
            default:
                ppf.v.b("onSkipToPrevious", new Object[0]);
                kd9 kd9Var = ((ppf) this.h).n;
                if (kd9Var != null) {
                    r0f.e("Must be called from the main thread.");
                    if (!kd9Var.w()) {
                        kd9.t();
                        break;
                    } else {
                        kd9.x(new ffd(kd9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // iz6
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    qia.D((qia.O0 + 1) % 3);
                    MusicPlayerService.g();
                    i20 i20Var = i20.S2;
                    if (i20Var != null) {
                        i20Var.Y0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (qia.J0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    wz6 wz6Var = MusicPlayerService.w;
                    if (wz6Var != null) {
                        wz6Var.s0(qia.J0 ? 1 : 0);
                    }
                    i20 i20Var2 = i20.S2;
                    if (i20Var2 != null) {
                        i20Var2.Y0();
                    }
                }
                a77 a77Var = MediaController.z().v0;
                if (a77Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(a77Var, false);
                    break;
                }
                break;
            default:
                ppf ppfVar = (ppf) obj;
                ppf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -ppfVar.e.c;
                            kd9 kd9Var = ppfVar.n;
                            if (kd9Var != null) {
                                long min = Math.min(kd9Var.g(), Math.max(0L, kd9Var.a() + j));
                                kd9 kd9Var2 = ppfVar.n;
                                if (kd9Var2 != null) {
                                    kd9Var2.q(new xy6(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            uda udaVar = ppfVar.d;
                            if (udaVar != null) {
                                udaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            uda udaVar2 = ppfVar.d;
                            if (udaVar2 != null) {
                                udaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = ppfVar.e.c;
                            kd9 kd9Var3 = ppfVar.n;
                            if (kd9Var3 != null) {
                                long min2 = Math.min(kd9Var3.g(), Math.max(0L, kd9Var3.a() + j2));
                                kd9 kd9Var4 = ppfVar.n;
                                if (kd9Var4 != null) {
                                    kd9Var4.q(new xy6(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(ppfVar.g);
                ppfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // iz6
    public final boolean i(Intent intent) {
        kd9 kd9Var;
        switch (this.g) {
            case 1:
                ppf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (kd9Var = ((ppf) this.h).n) == null) {
                    return true;
                }
                kd9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // iz6
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.z().U(MediaController.z().v0, true);
                break;
            default:
                ppf.v.b("onPause", new Object[0]);
                kd9 kd9Var = ((ppf) this.h).n;
                if (kd9Var != null) {
                    kd9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // iz6
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.z().V(MediaController.z().v0);
                break;
            default:
                ppf.v.b("onPlay", new Object[0]);
                kd9 kd9Var = ((ppf) this.h).n;
                if (kd9Var != null) {
                    kd9Var.r();
                    break;
                }
                break;
        }
    }
}
