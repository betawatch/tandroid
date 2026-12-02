// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class zm7 extends g07 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zm7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // g07
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null) {
                    MediaController.z().k0(z77Var, (j / 1000) / ((float) z77Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                sqf.v.b("onSeekTo %d", Long.valueOf(j));
                pe9 pe9Var = ((sqf) obj).n;
                if (pe9Var != null) {
                    pe9Var.q(new vz6(j));
                    break;
                }
                break;
        }
    }

    @Override // g07
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                wja.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null) {
                    musicPlayerService.a(z77Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // g07
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!wja.J0) {
                        MediaController.z().n0(2);
                    }
                } else if (wja.J0) {
                    MediaController.z().n0(0);
                }
                u07 u07Var = MusicPlayerService.w;
                if (u07Var != null) {
                    u07Var.w0(wja.J0 ? 1 : 0);
                }
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null) {
                    musicPlayerService.a(z77Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // g07
    public final void S() {
        switch (this.g) {
            case 0:
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null && z77Var.I3()) {
                    MediaController.z().X(false);
                    break;
                }
                break;
            default:
                sqf.v.b("onSkipToNext", new Object[0]);
                pe9 pe9Var = ((sqf) this.h).n;
                if (pe9Var != null) {
                    x1f.e("Must be called from the main thread.");
                    if (!pe9Var.w()) {
                        pe9.t();
                        break;
                    } else {
                        pe9.x(new jgd(pe9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // g07
    public final void V() {
        switch (this.g) {
            case 0:
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null && z77Var.I3()) {
                    MediaController.z().Y();
                    break;
                }
                break;
            default:
                sqf.v.b("onSkipToPrevious", new Object[0]);
                pe9 pe9Var = ((sqf) this.h).n;
                if (pe9Var != null) {
                    x1f.e("Must be called from the main thread.");
                    if (!pe9Var.w()) {
                        pe9.t();
                        break;
                    } else {
                        pe9.x(new jgd(pe9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // g07
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    wja.D((wja.O0 + 1) % 3);
                    MusicPlayerService.g();
                    s20 s20Var = s20.O2;
                    if (s20Var != null) {
                        s20Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (wja.J0) {
                        MediaController.z().n0(0);
                    } else {
                        MediaController.z().n0(2);
                    }
                    u07 u07Var = MusicPlayerService.w;
                    if (u07Var != null) {
                        u07Var.w0(wja.J0 ? 1 : 0);
                    }
                    s20 s20Var2 = s20.O2;
                    if (s20Var2 != null) {
                        s20Var2.S0();
                    }
                }
                z77 z77Var = MediaController.z().v0;
                if (z77Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(z77Var, false);
                    break;
                }
                break;
            default:
                sqf sqfVar = (sqf) obj;
                sqf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -sqfVar.e.c;
                            pe9 pe9Var = sqfVar.n;
                            if (pe9Var != null) {
                                long min = Math.min(pe9Var.g(), Math.max(0L, pe9Var.a() + j));
                                pe9 pe9Var2 = sqfVar.n;
                                if (pe9Var2 != null) {
                                    pe9Var2.q(new vz6(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            zea zeaVar = sqfVar.d;
                            if (zeaVar != null) {
                                zeaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            zea zeaVar2 = sqfVar.d;
                            if (zeaVar2 != null) {
                                zeaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = sqfVar.e.c;
                            pe9 pe9Var3 = sqfVar.n;
                            if (pe9Var3 != null) {
                                long min2 = Math.min(pe9Var3.g(), Math.max(0L, pe9Var3.a() + j2));
                                pe9 pe9Var4 = sqfVar.n;
                                if (pe9Var4 != null) {
                                    pe9Var4.q(new vz6(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(sqfVar.g);
                sqfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // g07
    public final boolean i(Intent intent) {
        pe9 pe9Var;
        switch (this.g) {
            case 1:
                sqf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (pe9Var = ((sqf) this.h).n) == null) {
                    return true;
                }
                pe9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // g07
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.z().U(MediaController.z().v0, true);
                break;
            default:
                sqf.v.b("onPause", new Object[0]);
                pe9 pe9Var = ((sqf) this.h).n;
                if (pe9Var != null) {
                    pe9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // g07
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.z().V(MediaController.z().v0);
                break;
            default:
                sqf.v.b("onPlay", new Object[0]);
                pe9 pe9Var = ((sqf) this.h).n;
                if (pe9Var != null) {
                    pe9Var.r();
                    break;
                }
                break;
        }
    }
}
