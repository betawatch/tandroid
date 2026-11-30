// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class xk7 extends hy6 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xk7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // hy6
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null) {
                    MediaController.z().l0(y57Var, (j / 1000) / ((float) y57Var.L0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                xnf.v.b("onSeekTo %d", Long.valueOf(j));
                dc9 dc9Var = ((xnf) obj).n;
                if (dc9Var != null) {
                    dc9Var.q(new wx6(j));
                    break;
                }
                break;
        }
    }

    @Override // hy6
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                kha.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null) {
                    musicPlayerService.a(y57Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // hy6
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!kha.J0) {
                        MediaController.z().o0(2);
                    }
                } else if (kha.J0) {
                    MediaController.z().o0(0);
                }
                vy6 vy6Var = MusicPlayerService.w;
                if (vy6Var != null) {
                    vy6Var.v0(kha.J0 ? 1 : 0);
                }
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null) {
                    musicPlayerService.a(y57Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // hy6
    public final void S() {
        switch (this.g) {
            case 0:
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null && y57Var.I3()) {
                    MediaController.z().Y(false);
                    break;
                }
                break;
            default:
                xnf.v.b("onSkipToNext", new Object[0]);
                dc9 dc9Var = ((xnf) this.h).n;
                if (dc9Var != null) {
                    vye.e("Must be called from the main thread.");
                    if (!dc9Var.w()) {
                        dc9.t();
                        break;
                    } else {
                        dc9.x(new ndd(dc9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // hy6
    public final void V() {
        switch (this.g) {
            case 0:
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null && y57Var.I3()) {
                    MediaController.z().Z();
                    break;
                }
                break;
            default:
                xnf.v.b("onSkipToPrevious", new Object[0]);
                dc9 dc9Var = ((xnf) this.h).n;
                if (dc9Var != null) {
                    vye.e("Must be called from the main thread.");
                    if (!dc9Var.w()) {
                        dc9.t();
                        break;
                    } else {
                        dc9.x(new ndd(dc9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // hy6
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    kha.D((kha.O0 + 1) % 3);
                    MusicPlayerService.g();
                    i20 i20Var = i20.S2;
                    if (i20Var != null) {
                        i20Var.Y0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (kha.J0) {
                        MediaController.z().o0(0);
                    } else {
                        MediaController.z().o0(2);
                    }
                    vy6 vy6Var = MusicPlayerService.w;
                    if (vy6Var != null) {
                        vy6Var.v0(kha.J0 ? 1 : 0);
                    }
                    i20 i20Var2 = i20.S2;
                    if (i20Var2 != null) {
                        i20Var2.Y0();
                    }
                }
                y57 y57Var = MediaController.z().v0;
                if (y57Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(y57Var, false);
                    break;
                }
                break;
            default:
                xnf xnfVar = (xnf) obj;
                xnf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -xnfVar.e.c;
                            dc9 dc9Var = xnfVar.n;
                            if (dc9Var != null) {
                                long min = Math.min(dc9Var.g(), Math.max(0L, dc9Var.a() + j));
                                dc9 dc9Var2 = xnfVar.n;
                                if (dc9Var2 != null) {
                                    dc9Var2.q(new wx6(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            oca ocaVar = xnfVar.d;
                            if (ocaVar != null) {
                                ocaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            oca ocaVar2 = xnfVar.d;
                            if (ocaVar2 != null) {
                                ocaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = xnfVar.e.c;
                            dc9 dc9Var3 = xnfVar.n;
                            if (dc9Var3 != null) {
                                long min2 = Math.min(dc9Var3.g(), Math.max(0L, dc9Var3.a() + j2));
                                dc9 dc9Var4 = xnfVar.n;
                                if (dc9Var4 != null) {
                                    dc9Var4.q(new wx6(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(xnfVar.g);
                xnfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // hy6
    public final boolean i(Intent intent) {
        dc9 dc9Var;
        switch (this.g) {
            case 1:
                xnf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (dc9Var = ((xnf) this.h).n) == null) {
                    return true;
                }
                dc9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // hy6
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.z().V(MediaController.z().v0, true);
                break;
            default:
                xnf.v.b("onPause", new Object[0]);
                dc9 dc9Var = ((xnf) this.h).n;
                if (dc9Var != null) {
                    dc9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // hy6
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.z().W(MediaController.z().v0);
                break;
            default:
                xnf.v.b("onPlay", new Object[0]);
                dc9 dc9Var = ((xnf) this.h).n;
                if (dc9Var != null) {
                    dc9Var.r();
                    break;
                }
                break;
        }
    }
}
