// default package

import android.content.Intent;
import android.view.KeyEvent;
import com.google.android.gms.cast.framework.media.MediaIntentReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class wp7 extends e37 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wp7(Object obj, byte b) {
        super((byte) 1);
        this.g = b;
        this.h = obj;
    }

    @Override // e37
    public final void G(long j) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null) {
                    MediaController.y().f0(xa7Var, (j / 1000) / ((float) xa7Var.M0()));
                    boolean z = MusicPlayerService.s;
                    ((MusicPlayerService) obj).f(j);
                    break;
                }
                break;
            default:
                qvf.v.b("onSeekTo %d", Long.valueOf(j));
                ri9 ri9Var = ((qvf) obj).n;
                if (ri9Var != null) {
                    ri9Var.q(new s27(j));
                    break;
                }
                break;
        }
    }

    @Override // e37
    public final void M(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                doa.D(i != 1 ? (i == 2 || i == 3) ? 1 : 0 : 2);
                MusicPlayerService.g();
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null) {
                    musicPlayerService.a(xa7Var, false);
                    break;
                }
                break;
            default:
                super.M(i);
                break;
        }
    }

    @Override // e37
    public final void P(int i) {
        switch (this.g) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.h;
                if (i == 1 || i == 2) {
                    if (!doa.J0) {
                        MediaController.y().j0(2);
                    }
                } else if (doa.J0) {
                    MediaController.y().j0(0);
                }
                s37 s37Var = MusicPlayerService.w;
                if (s37Var != null) {
                    s37Var.r0(doa.J0 ? 1 : 0);
                }
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null) {
                    musicPlayerService.a(xa7Var, false);
                    break;
                }
                break;
            default:
                super.P(i);
                break;
        }
    }

    @Override // e37
    public final void S() {
        switch (this.g) {
            case 0:
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null && xa7Var.K3()) {
                    MediaController.y().S(false);
                    break;
                }
                break;
            default:
                qvf.v.b("onSkipToNext", new Object[0]);
                ri9 ri9Var = ((qvf) this.h).n;
                if (ri9Var != null) {
                    z6f.e("Must be called from the main thread.");
                    if (!ri9Var.w()) {
                        ri9.t();
                        break;
                    } else {
                        ri9.x(new hld(ri9Var, (byte) 2));
                        break;
                    }
                }
                break;
        }
    }

    @Override // e37
    public final void V() {
        switch (this.g) {
            case 0:
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null && xa7Var.K3()) {
                    MediaController.y().T();
                    break;
                }
                break;
            default:
                qvf.v.b("onSkipToPrevious", new Object[0]);
                ri9 ri9Var = ((qvf) this.h).n;
                if (ri9Var != null) {
                    z6f.e("Must be called from the main thread.");
                    if (!ri9Var.w()) {
                        ri9.t();
                        break;
                    } else {
                        ri9.x(new hld(ri9Var, (byte) 1));
                        break;
                    }
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // e37
    public final void f(String str) {
        byte b = this.g;
        Object obj = this.h;
        switch (b) {
            case 0:
                MusicPlayerService musicPlayerService = (MusicPlayerService) obj;
                if ("org.telegram.android.musicplayer.repeat".equals(str)) {
                    doa.D((doa.O0 + 1) % 3);
                    MusicPlayerService.g();
                    p30 p30Var = p30.O2;
                    if (p30Var != null) {
                        p30Var.S0();
                    }
                } else if ("org.telegram.android.musicplayer.shuffle".equals(str)) {
                    if (doa.J0) {
                        MediaController.y().j0(0);
                    } else {
                        MediaController.y().j0(2);
                    }
                    s37 s37Var = MusicPlayerService.w;
                    if (s37Var != null) {
                        s37Var.r0(doa.J0 ? 1 : 0);
                    }
                    p30 p30Var2 = p30.O2;
                    if (p30Var2 != null) {
                        p30Var2.S0();
                    }
                }
                xa7 xa7Var = MediaController.y().v0;
                if (xa7Var != null) {
                    boolean z = MusicPlayerService.s;
                    musicPlayerService.a(xa7Var, false);
                    break;
                }
                break;
            default:
                qvf qvfVar = (qvf) obj;
                qvf.v.b("onCustomAction with action = %s", str);
                switch (str.hashCode()) {
                    case -1699820260:
                        if (str.equals(MediaIntentReceiver.ACTION_REWIND)) {
                            long j = -qvfVar.e.c;
                            ri9 ri9Var = qvfVar.n;
                            if (ri9Var != null) {
                                long min = Math.min(ri9Var.g(), Math.max(0L, ri9Var.a() + j));
                                ri9 ri9Var2 = qvfVar.n;
                                if (ri9Var2 != null) {
                                    ri9Var2.q(new s27(min));
                                    break;
                                }
                            }
                        }
                        break;
                    case -668151673:
                        if (str.equals(MediaIntentReceiver.ACTION_STOP_CASTING)) {
                            dja djaVar = qvfVar.d;
                            if (djaVar != null) {
                                djaVar.b(true);
                                break;
                            }
                        }
                        break;
                    case -124479363:
                        if (str.equals(MediaIntentReceiver.ACTION_DISCONNECT)) {
                            dja djaVar2 = qvfVar.d;
                            if (djaVar2 != null) {
                                djaVar2.b(false);
                                break;
                            }
                        }
                        break;
                    case 1362116196:
                        if (str.equals(MediaIntentReceiver.ACTION_FORWARD)) {
                            long j2 = qvfVar.e.c;
                            ri9 ri9Var3 = qvfVar.n;
                            if (ri9Var3 != null) {
                                long min2 = Math.min(ri9Var3.g(), Math.max(0L, ri9Var3.a() + j2));
                                ri9 ri9Var4 = qvfVar.n;
                                if (ri9Var4 != null) {
                                    ri9Var4.q(new s27(min2));
                                    break;
                                }
                            }
                        }
                        break;
                }
                Intent intent = new Intent(str);
                intent.setComponent(qvfVar.g);
                qvfVar.a.sendBroadcast(intent);
                break;
        }
    }

    @Override // e37
    public final boolean i(Intent intent) {
        ri9 ri9Var;
        switch (this.g) {
            case 1:
                qvf.v.b("onMediaButtonEvent", new Object[0]);
                KeyEvent keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT");
                if (keyEvent == null) {
                    return true;
                }
                if ((keyEvent.getKeyCode() != 127 && keyEvent.getKeyCode() != 126) || (ri9Var = ((qvf) this.h).n) == null) {
                    return true;
                }
                ri9Var.r();
                return true;
            default:
                return super.i(intent);
        }
    }

    @Override // e37
    public final void k() {
        switch (this.g) {
            case 0:
                MediaController.y().P(MediaController.y().v0, true);
                break;
            default:
                qvf.v.b("onPause", new Object[0]);
                ri9 ri9Var = ((qvf) this.h).n;
                if (ri9Var != null) {
                    ri9Var.r();
                    break;
                }
                break;
        }
    }

    @Override // e37
    public final void n() {
        switch (this.g) {
            case 0:
                MediaController.y().Q(MediaController.y().v0);
                break;
            default:
                qvf.v.b("onPlay", new Object[0]);
                ri9 ri9Var = ((qvf) this.h).n;
                if (ri9Var != null) {
                    ri9Var.r();
                    break;
                }
                break;
        }
    }
}
