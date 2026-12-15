// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vq6 extends dg9 {
    public final Context c;
    public final /* synthetic */ wq6 d;

    public vq6(wq6 wq6Var, Context context) {
        this.d = wq6Var;
        this.c = context;
    }

    @Override // jg9
    public final void A(fh9 fh9Var) {
        View view = fh9Var.a;
        if (view instanceof fq6) {
            ((fq6) view).a();
        }
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int b = fh9Var.b();
        wq6 wq6Var = this.d;
        if (wq6Var.R == b || wq6Var.y == b) {
            return true;
        }
        if (b >= wq6Var.E && b < wq6Var.F) {
            return true;
        }
        if ((b < wq6Var.I || b >= wq6Var.J) && b != wq6Var.O) {
            return b >= wq6Var.V && b < wq6Var.W;
        }
        return true;
    }

    @Override // jg9
    public final int b() {
        return this.d.Y;
    }

    @Override // jg9
    public final int d(int i) {
        wq6 wq6Var = this.d;
        if (i == wq6Var.r) {
            return 0;
        }
        if (i == wq6Var.s || i == wq6Var.M || i == wq6Var.T || i == wq6Var.Q) {
            return 1;
        }
        if (i == wq6Var.w) {
            return 2;
        }
        if (i == wq6Var.y) {
            return 3;
        }
        if (i == wq6Var.x || i == wq6Var.K || i == wq6Var.N || i == wq6Var.S || i == wq6Var.U) {
            return 4;
        }
        if (i >= wq6Var.E && i < wq6Var.F) {
            return 5;
        }
        if (i >= wq6Var.I && i < wq6Var.J) {
            return 5;
        }
        if (i == wq6Var.G) {
            return 6;
        }
        if (i == wq6Var.L) {
            return 7;
        }
        if (i == wq6Var.O) {
            return 8;
        }
        if (i == wq6Var.P) {
            return 9;
        }
        if (i == wq6Var.R) {
            return 10;
        }
        if (i < wq6Var.V || i >= wq6Var.W) {
            return i == wq6Var.H ? 11 : 1;
        }
        return 10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00f2, code lost:
    
        if (r15 == (r0.F - 1)) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0106, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0104, code lost:
    
        if (r15 == (r0.J - 1)) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    @Override // jg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(fh9 fh9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        wq6 wq6Var = this.d;
        ArrayList arrayList = wq6Var.j0;
        long j = wq6Var.f;
        long j2 = wq6Var.n;
        int i3 = fh9Var.f;
        View view = fh9Var.a;
        boolean z = true;
        if (i3 == 1) {
            wl5 wl5Var = (wl5) view;
            if (i == wq6Var.s) {
                if (wq6Var.p0 && j == glc.h(wq6Var.getAccountInstance().a).n) {
                    wl5Var.setText(ii6.M0(2131746233, null));
                    return;
                } else if (j == glc.h(wq6Var.getAccountInstance().a).n) {
                    wl5Var.setText(ii6.M0(2131752369, null));
                    return;
                } else {
                    wl5Var.setText(ii6.M0(2131746962, null));
                    return;
                }
            }
            if (i == wq6Var.M) {
                wl5Var.setText(ii6.M0(2131745652, null));
                return;
            } else if (i == wq6Var.Q) {
                wl5Var.setText(ii6.M0(2131748598, null));
                return;
            } else {
                if (i == wq6Var.T) {
                    wl5Var.setText(ii6.M0(2131748599, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            ac6 ac6Var = (ac6) view;
            ac6Var.setCanEdit(j == glc.h(wq6Var.getAccountInstance().a).n);
            if (wq6Var.p0 && j == glc.h(wq6Var.getAccountInstance().a).n) {
                if (wq6Var.d != null) {
                    ac6Var.setLink("https://t.me/" + bf2.K(wq6Var.c, false));
                    ac6Var.e(0, null, false);
                    ac6Var.b(true);
                    return;
                }
                return;
            }
            ac6Var.b(!wq6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = wq6Var.e;
            if (tL_chatInviteExported2 != null) {
                ac6Var.setLink(tL_chatInviteExported2.link);
                ac6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                ac6Var.setLink(null);
                ac6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            y43 y43Var = (y43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = eyb.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            gzb.x(y43Var, drawable, i4, null, mode);
            gzb.x(y43Var, drawable2, eyb.e7, null, mode);
            lp2 lp2Var = new lp2(drawable, drawable2);
            String M0 = ii6.M0(2131751672, null);
            boolean z2 = !arrayList.isEmpty();
            y43Var.a.l(M0, false);
            y43Var.b.setImageDrawable(lp2Var);
            y43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = wq6Var.E;
            if (i < i5 || i >= wq6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) wq6Var.k0.get(i - wq6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            tq6 tq6Var = (tq6) view;
            tq6Var.b(tL_chatInviteExported, i - wq6Var.E);
            tq6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                ovb ovbVar = (ovb) view;
                TLRPC.ChatFull N0 = wq6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = wq6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !bf2.V(M02)) {
                    ovbVar.setText(ii6.M0(2131752350, null));
                    break;
                } else {
                    ovbVar.setText(ii6.M0(2131752349, null));
                    break;
                }
                break;
            case 10:
                fq6 fq6Var = (fq6) view;
                if (i != wq6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) wq6Var.n0.get(i - wq6Var.V);
                    TLRPC.User user2 = (TLRPC.User) wq6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != wq6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            fq6Var.c(user, by2.m(0, user.first_name, user.last_name), ii6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = wq6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = wq6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                ovb ovbVar2 = (ovb) view;
                if (i == wq6Var.H) {
                    TLRPC.ChatFull N02 = wq6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = wq6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !bf2.V(M03)) {
                        ovbVar2.setText(ii6.M0(2131752350, null));
                        break;
                    } else {
                        ovbVar2.setText(ii6.M0(2131752349, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View view;
        ayb aybVar;
        ayb aybVar2;
        wq6 wq6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new wl5(context, 23);
                break;
            case 2:
                ac6 ac6Var = new ac6(this.c, wq6Var, null, true, wq6Var.h);
                ac6Var.setPermanent(true);
                ac6Var.setDelegate(new uq6(this, ac6Var));
                view = ac6Var;
                break;
            case 3:
                aybVar = ((e) wq6Var).resourceProvider;
                view = new y43(64, aybVar, context);
                break;
            case 4:
                view = new ama(context, (qs9) null);
                break;
            case 5:
                view = new tq6(wq6Var, context);
                break;
            case 6:
                ro4 ro4Var = new ro4(context, null);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(9);
                ro4Var.x = false;
                view = ro4Var;
                break;
            case 7:
                view = new ama(context, (qs9) null);
                break;
            case 8:
                wwb wwbVar = new wwb(context);
                wwbVar.b(ii6.M0(2131751534, null), false);
                gzb.X(wwbVar.getTextView(), eyb.j7, null);
                view = wwbVar;
                break;
            case 9:
                view = new ovb(context);
                break;
            case 10:
                view = new fq6(this.c, 8, 6, false, null);
                break;
            case 11:
                aybVar2 = ((e) wq6Var).resourceProvider;
                view = new ovb(context, aybVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new pq6(context), j3f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                gzb.X(textView, eyb.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(ii6.M0(wq6Var.h ? 2131746514 : 2131746515, null));
                b6Var.addView(textView, j3f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return e37.h(view, view, -1, -2);
    }
}
