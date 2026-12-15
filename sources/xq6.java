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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xq6 extends fg9 {
    public final Context c;
    public final /* synthetic */ yq6 d;

    public xq6(yq6 yq6Var, Context context) {
        this.d = yq6Var;
        this.c = context;
    }

    @Override // lg9
    public final void A(hh9 hh9Var) {
        View view = hh9Var.a;
        if (view instanceof hq6) {
            ((hq6) view).a();
        }
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int b = hh9Var.b();
        yq6 yq6Var = this.d;
        if (yq6Var.R == b || yq6Var.y == b) {
            return true;
        }
        if (b >= yq6Var.E && b < yq6Var.F) {
            return true;
        }
        if ((b < yq6Var.I || b >= yq6Var.J) && b != yq6Var.O) {
            return b >= yq6Var.V && b < yq6Var.W;
        }
        return true;
    }

    @Override // lg9
    public final int b() {
        return this.d.Y;
    }

    @Override // lg9
    public final int d(int i) {
        yq6 yq6Var = this.d;
        if (i == yq6Var.r) {
            return 0;
        }
        if (i == yq6Var.s || i == yq6Var.M || i == yq6Var.T || i == yq6Var.Q) {
            return 1;
        }
        if (i == yq6Var.w) {
            return 2;
        }
        if (i == yq6Var.y) {
            return 3;
        }
        if (i == yq6Var.x || i == yq6Var.K || i == yq6Var.N || i == yq6Var.S || i == yq6Var.U) {
            return 4;
        }
        if (i >= yq6Var.E && i < yq6Var.F) {
            return 5;
        }
        if (i >= yq6Var.I && i < yq6Var.J) {
            return 5;
        }
        if (i == yq6Var.G) {
            return 6;
        }
        if (i == yq6Var.L) {
            return 7;
        }
        if (i == yq6Var.O) {
            return 8;
        }
        if (i == yq6Var.P) {
            return 9;
        }
        if (i == yq6Var.R) {
            return 10;
        }
        if (i < yq6Var.V || i >= yq6Var.W) {
            return i == yq6Var.H ? 11 : 1;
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
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        yq6 yq6Var = this.d;
        ArrayList arrayList = yq6Var.j0;
        long j = yq6Var.f;
        long j2 = yq6Var.n;
        int i3 = hh9Var.f;
        View view = hh9Var.a;
        boolean z = true;
        if (i3 == 1) {
            yl5 yl5Var = (yl5) view;
            if (i == yq6Var.s) {
                if (yq6Var.p0 && j == ilc.h(yq6Var.getAccountInstance().a).n) {
                    yl5Var.setText(ki6.M0(2131746233, null));
                    return;
                } else if (j == ilc.h(yq6Var.getAccountInstance().a).n) {
                    yl5Var.setText(ki6.M0(2131752369, null));
                    return;
                } else {
                    yl5Var.setText(ki6.M0(2131746962, null));
                    return;
                }
            }
            if (i == yq6Var.M) {
                yl5Var.setText(ki6.M0(2131745652, null));
                return;
            } else if (i == yq6Var.Q) {
                yl5Var.setText(ki6.M0(2131748598, null));
                return;
            } else {
                if (i == yq6Var.T) {
                    yl5Var.setText(ki6.M0(2131748599, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            cc6 cc6Var = (cc6) view;
            cc6Var.setCanEdit(j == ilc.h(yq6Var.getAccountInstance().a).n);
            if (yq6Var.p0 && j == ilc.h(yq6Var.getAccountInstance().a).n) {
                if (yq6Var.d != null) {
                    cc6Var.setLink("https://t.me/" + bf2.K(yq6Var.c, false));
                    cc6Var.e(0, null, false);
                    cc6Var.b(true);
                    return;
                }
                return;
            }
            cc6Var.b(!yq6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = yq6Var.e;
            if (tL_chatInviteExported2 != null) {
                cc6Var.setLink(tL_chatInviteExported2.link);
                cc6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                cc6Var.setLink(null);
                cc6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            y43 y43Var = (y43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = gyb.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            izb.x(y43Var, drawable, i4, null, mode);
            izb.x(y43Var, drawable2, gyb.e7, null, mode);
            lp2 lp2Var = new lp2(drawable, drawable2);
            String M0 = ki6.M0(2131751672, null);
            boolean z2 = !arrayList.isEmpty();
            y43Var.a.l(M0, false);
            y43Var.b.setImageDrawable(lp2Var);
            y43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = yq6Var.E;
            if (i < i5 || i >= yq6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) yq6Var.k0.get(i - yq6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            vq6 vq6Var = (vq6) view;
            vq6Var.b(tL_chatInviteExported, i - yq6Var.E);
            vq6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                qvb qvbVar = (qvb) view;
                TLRPC.ChatFull N0 = yq6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = yq6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !bf2.V(M02)) {
                    qvbVar.setText(ki6.M0(2131752350, null));
                    break;
                } else {
                    qvbVar.setText(ki6.M0(2131752349, null));
                    break;
                }
                break;
            case 10:
                hq6 hq6Var = (hq6) view;
                if (i != yq6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) yq6Var.n0.get(i - yq6Var.V);
                    TLRPC.User user2 = (TLRPC.User) yq6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != yq6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            hq6Var.c(user, by2.m(0, user.first_name, user.last_name), ki6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = yq6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = yq6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                qvb qvbVar2 = (qvb) view;
                if (i == yq6Var.H) {
                    TLRPC.ChatFull N02 = yq6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = yq6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !bf2.V(M03)) {
                        qvbVar2.setText(ki6.M0(2131752350, null));
                        break;
                    } else {
                        qvbVar2.setText(ki6.M0(2131752349, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        cyb cybVar;
        cyb cybVar2;
        yq6 yq6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new yl5(context, 23);
                break;
            case 2:
                cc6 cc6Var = new cc6(this.c, yq6Var, null, true, yq6Var.h);
                cc6Var.setPermanent(true);
                cc6Var.setDelegate(new wq6(this, cc6Var));
                view = cc6Var;
                break;
            case 3:
                cybVar = ((e) yq6Var).resourceProvider;
                view = new y43(64, cybVar, context);
                break;
            case 4:
                view = new cma(context, (ss9) null);
                break;
            case 5:
                view = new vq6(yq6Var, context);
                break;
            case 6:
                ro4 ro4Var = new ro4(context, null);
                ro4Var.setIsSingleCell(true);
                ro4Var.setViewType(9);
                ro4Var.x = false;
                view = ro4Var;
                break;
            case 7:
                view = new cma(context, (ss9) null);
                break;
            case 8:
                ywb ywbVar = new ywb(context);
                ywbVar.b(ki6.M0(2131751534, null), false);
                izb.X(ywbVar.getTextView(), gyb.j7, null);
                view = ywbVar;
                break;
            case 9:
                view = new qvb(context);
                break;
            case 10:
                view = new hq6(this.c, 8, 6, false, null);
                break;
            case 11:
                cybVar2 = ((e) yq6Var).resourceProvider;
                view = new qvb(context, cybVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new rq6(context), l3f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                izb.X(textView, gyb.a9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(ki6.M0(yq6Var.h ? 2131746514 : 2131746515, null));
                b6Var.addView(textView, l3f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return g37.h(view, view, -1, -2);
    }
}
