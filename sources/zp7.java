// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zp7 extends h37 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zp7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // h37
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null) {
                    MediaController.y().f0(ab7Var, (j / 1000) / ((float) ab7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                awf.v.b("onSeekTo %d", Long.valueOf(j));
                ui9 ui9Var = ((awf) obj).n;
                if (ui9Var != null) {
                    ui9Var.q(new v27(j));
                    break;
                }
                break;
        }
    }

    @Override // h37
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                goa.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null) {
                    musicPlayerService.a(ab7Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // h37
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!goa.J0) {
                        MediaController.y().j0(2);
                    }
                } else if (goa.J0) {
                    MediaController.y().j0(0);
                }
                v37 v37Var = MusicPlayerService.w;
                if (v37Var != null) {
                    v37Var.r0(goa.J0 ? 1 : 0);
                }
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null) {
                    musicPlayerService.a(ab7Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // h37
    public final void S() {
        switch (this.g) {
            case 0:
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null && ab7Var.K3()) {
                    MediaController.y().S(false);
                    break;
                }
                break;
            default:
                awf.v.b("onSkipToNext", new Object[0]);
                ui9 ui9Var = ((awf) this.h).n;
                if (ui9Var != null) {
                    j7f.e("Must be called from the main thread.");
                    if (!ui9Var.w()) {
                        ui9.t();
                        break;
                    } else {
                        ui9.x(new qld(ui9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // h37
    public final void V() {
        switch (this.g) {
            case 0:
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null && ab7Var.K3()) {
                    MediaController.y().T();
                    break;
                }
                break;
            default:
                awf.v.b("onSkipToPrevious", new Object[0]);
                ui9 ui9Var = ((awf) this.h).n;
                if (ui9Var != null) {
                    j7f.e("Must be called from the main thread.");
                    if (!ui9Var.w()) {
                        ui9.t();
                        break;
                    } else {
                        ui9.x(new qld(ui9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // h37
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    goa.D((goa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (goa.J0) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(2);
                    }
                    v37 v37Var = MusicPlayerService.w;
                    if (v37Var != null) {
                        v37Var.r0(goa.J0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.S0();
                    }
                }
                ab7 ab7Var = MediaController.y().v0;
                if (ab7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(ab7Var, false);
                    break;
                }
                break;
            default:
                awf awfVar = (awf) obj;
                awf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -awfVar.e.c;
                            ui9 ui9Var = awfVar.n;
                            if (ui9Var != null) {
                                long min = Math.min(ui9Var.g(), Math.max(0L, ui9Var.a() + j));
                                ui9 ui9Var2 = awfVar.n;
                                if (ui9Var2 != null) {
                                    ui9Var2.q(new v27(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            gja gjaVar = awfVar.d;
                            if (gjaVar != null) {
                                gjaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            gja gjaVar2 = awfVar.d;
                            if (gjaVar2 != null) {
                                gjaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = awfVar.e.c;
                            ui9 ui9Var3 = awfVar.n;
                            if (ui9Var3 != null) {
                                long min2 = Math.min(ui9Var3.g(), Math.max(0L, ui9Var3.a() + j2));
                                ui9 ui9Var4 = awfVar.n;
                                if (ui9Var4 != null) {
                                    ui9Var4.q(new v27(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(awfVar.g);
                awfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // h37
    public final boolean i(Intent intent) {
        ui9 ui9Var;
        switch (this.g) {
            case 1:
                awf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (ui9Var = ((awf) this.h).n) == null) {
                    return true;
                }
                ui9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // h37
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.y().P(MediaController.y().v0, true);
                break;
            default:
                awf.v.b("onPause", new Object[0]);
                ui9 ui9Var = ((awf) this.h).n;
                if (ui9Var != null) {
                    ui9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // h37
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.y().Q(MediaController.y().v0);
                break;
            default:
                awf.v.b("onPlay", new Object[0]);
                ui9 ui9Var = ((awf) this.h).n;
                if (ui9Var != null) {
                    ui9Var.r();
                    break;
                }
                break;
        }
    }
}
