// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zm7 extends h07 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zm7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // h07
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null) {
                    MediaController.z().k0(a87Var, (j / 1000) / ((float) a87Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                rqf.v.b("onSeekTo %d", Long.valueOf(j));
                oe9 oe9Var = ((rqf) obj).n;
                if (oe9Var != null) {
                    oe9Var.q(new wz6(j));
                    break;
                }
                break;
        }
    }

    @Override // h07
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                vja.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null) {
                    musicPlayerService.a(a87Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // h07
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!vja.J0) {
                        MediaController.z().n0(2);
                    }
                } else if (vja.J0) {
                    MediaController.z().n0(0);
                }
                v07 v07Var = MusicPlayerService.w;
                if (v07Var != null) {
                    v07Var.w0(vja.J0 ? 1 : 0);
                }
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null) {
                    musicPlayerService.a(a87Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // h07
    public final void S() {
        switch (this.g) {
            case 0:
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null && a87Var.I3()) {
                    MediaController.z().X(false);
                    break;
                }
                break;
            default:
                rqf.v.b("onSkipToNext", new Object[0]);
                oe9 oe9Var = ((rqf) this.h).n;
                if (oe9Var != null) {
                    w1f.e("Must be called from the main thread.");
                    if (!oe9Var.w()) {
                        oe9.t();
                        break;
                    } else {
                        oe9.x(new igd(oe9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // h07
    public final void V() {
        switch (this.g) {
            case 0:
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null && a87Var.I3()) {
                    MediaController.z().Y();
                    break;
                }
                break;
            default:
                rqf.v.b("onSkipToPrevious", new Object[0]);
                oe9 oe9Var = ((rqf) this.h).n;
                if (oe9Var != null) {
                    w1f.e("Must be called from the main thread.");
                    if (!oe9Var.w()) {
                        oe9.t();
                        break;
                    } else {
                        oe9.x(new igd(oe9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // h07
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    vja.D((vja.O0 + 1) % 3);
                    MusicPlayerService.g();
                    s20 s20Var = s20.O2;
                    if (s20Var != null) {
                        s20Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (vja.J0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    v07 v07Var = MusicPlayerService.w;
                    if (v07Var != null) {
                        v07Var.w0(vja.J0 ? 1 : 0);
                    }
                    s20 s20Var2 = s20.O2;
                    if (s20Var2 != null) {
                        s20Var2.S0();
                    }
                }
                a87 a87Var = MediaController.z().v0;
                if (a87Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(a87Var, false);
                    break;
                }
                break;
            default:
                rqf rqfVar = (rqf) obj;
                rqf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -rqfVar.e.c;
                            oe9 oe9Var = rqfVar.n;
                            if (oe9Var != null) {
                                long min = Math.min(oe9Var.g(), Math.max(0L, oe9Var.a() + j));
                                oe9 oe9Var2 = rqfVar.n;
                                if (oe9Var2 != null) {
                                    oe9Var2.q(new wz6(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            yea yeaVar = rqfVar.d;
                            if (yeaVar != null) {
                                yeaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            yea yeaVar2 = rqfVar.d;
                            if (yeaVar2 != null) {
                                yeaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = rqfVar.e.c;
                            oe9 oe9Var3 = rqfVar.n;
                            if (oe9Var3 != null) {
                                long min2 = Math.min(oe9Var3.g(), Math.max(0L, oe9Var3.a() + j2));
                                oe9 oe9Var4 = rqfVar.n;
                                if (oe9Var4 != null) {
                                    oe9Var4.q(new wz6(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(rqfVar.g);
                rqfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // h07
    public final boolean i(Intent intent) {
        oe9 oe9Var;
        switch (this.g) {
            case 1:
                rqf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (oe9Var = ((rqf) this.h).n) == null) {
                    return true;
                }
                oe9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // h07
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.z().U(MediaController.z().v0, true);
                break;
            default:
                rqf.v.b("onPause", new Object[0]);
                oe9 oe9Var = ((rqf) this.h).n;
                if (oe9Var != null) {
                    oe9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // h07
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.z().V(MediaController.z().v0);
                break;
            default:
                rqf.v.b("onPlay", new Object[0]);
                oe9 oe9Var = ((rqf) this.h).n;
                if (oe9Var != null) {
                    oe9Var.r();
                    break;
                }
                break;
        }
    }
}
