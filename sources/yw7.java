// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class yw7 extends y97 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yw7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // y97
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null) {
                    MediaController.x().f0(qh7Var, (j / 1000) / ((float) qh7Var.P0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                n7g.v.b("onSeekTo %d", Long.valueOf(j));
                lq9 lq9Var = ((n7g) obj).n;
                if (lq9Var != null) {
                    lq9Var.q(new n97(j));
                    break;
                }
                break;
        }
    }

    @Override // y97
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                xwa.F(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null) {
                    musicPlayerService.a(qh7Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // y97
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!xwa.J0) {
                        MediaController.x().j0(2);
                    }
                } else if (xwa.J0) {
                    MediaController.x().j0(0);
                }
                ma7 ma7Var = MusicPlayerService.w;
                if (ma7Var != null) {
                    ma7Var.B0(xwa.J0 ? 1 : 0);
                }
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null) {
                    musicPlayerService.a(qh7Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // y97
    public final void S() {
        switch (this.g) {
            case 0:
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null && qh7Var.U3()) {
                    MediaController.x().S(false);
                    break;
                }
                break;
            default:
                n7g.v.b("onSkipToNext", new Object[0]);
                lq9 lq9Var = ((n7g) this.h).n;
                if (lq9Var != null) {
                    rjf.e("Must be called from the main thread.");
                    if (!lq9Var.w()) {
                        lq9.t();
                        break;
                    } else {
                        lq9.x(new mxd(lq9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // y97
    public final void V() {
        switch (this.g) {
            case 0:
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null && qh7Var.U3()) {
                    MediaController.x().T();
                    break;
                }
                break;
            default:
                n7g.v.b("onSkipToPrevious", new Object[0]);
                lq9 lq9Var = ((n7g) this.h).n;
                if (lq9Var != null) {
                    rjf.e("Must be called from the main thread.");
                    if (!lq9Var.w()) {
                        lq9.t();
                        break;
                    } else {
                        lq9.x(new mxd(lq9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // y97
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    xwa.F((xwa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    a50 a50Var = a50.R2;
                    if (a50Var != null) {
                        a50Var.T0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (xwa.J0) {
                        MediaController.x().j0(0);
                    } else {
                        MediaController.x().j0(2);
                    }
                    ma7 ma7Var = MusicPlayerService.w;
                    if (ma7Var != null) {
                        ma7Var.B0(xwa.J0 ? 1 : 0);
                    }
                    a50 a50Var2 = a50.R2;
                    if (a50Var2 != null) {
                        a50Var2.T0();
                    }
                }
                qh7 qh7Var = MediaController.x().y0;
                if (qh7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(qh7Var, false);
                    break;
                }
                break;
            default:
                n7g n7gVar = (n7g) obj;
                n7g.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -n7gVar.e.c;
                            lq9 lq9Var = n7gVar.n;
                            if (lq9Var != null) {
                                long min = Math.min(lq9Var.g(), Math.max(0L, lq9Var.a() + j));
                                lq9 lq9Var2 = n7gVar.n;
                                if (lq9Var2 != null) {
                                    lq9Var2.q(new n97(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            xra xraVar = n7gVar.d;
                            if (xraVar != null) {
                                xraVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            xra xraVar2 = n7gVar.d;
                            if (xraVar2 != null) {
                                xraVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = n7gVar.e.c;
                            lq9 lq9Var3 = n7gVar.n;
                            if (lq9Var3 != null) {
                                long min2 = Math.min(lq9Var3.g(), Math.max(0L, lq9Var3.a() + j2));
                                lq9 lq9Var4 = n7gVar.n;
                                if (lq9Var4 != null) {
                                    lq9Var4.q(new n97(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(n7gVar.g);
                n7gVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // y97
    public final boolean i(Intent intent) {
        lq9 lq9Var;
        switch (this.g) {
            case 1:
                n7g.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (lq9Var = ((n7g) this.h).n) == null) {
                    return true;
                }
                lq9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // y97
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.x().P(MediaController.x().y0, true);
                break;
            default:
                n7g.v.b("onPause", new Object[0]);
                lq9 lq9Var = ((n7g) this.h).n;
                if (lq9Var != null) {
                    lq9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // y97
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.x().Q(MediaController.x().y0);
                break;
            default:
                n7g.v.b("onPlay", new Object[0]);
                lq9 lq9Var = ((n7g) this.h).n;
                if (lq9Var != null) {
                    lq9Var.r();
                    break;
                }
                break;
        }
    }
}
