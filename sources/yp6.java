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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yp6 extends xe9 {
    public final Context c;
    public final /* synthetic */ zp6 d;

    public yp6(zp6 zp6Var, Context context) {
        this.d = zp6Var;
        this.c = context;
    }

    @Override // df9
    public final void A(zf9 zf9Var) {
        View view = zf9Var.a;
        if (view instanceof ip6) {
            ((ip6) view).a();
        }
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        int b = zf9Var.b();
        zp6 zp6Var = this.d;
        if (zp6Var.R == b || zp6Var.y == b) {
            return true;
        }
        if (b >= zp6Var.E && b < zp6Var.F) {
            return true;
        }
        if ((b < zp6Var.I || b >= zp6Var.J) && b != zp6Var.O) {
            return b >= zp6Var.V && b < zp6Var.W;
        }
        return true;
    }

    @Override // df9
    public final int b() {
        return this.d.Y;
    }

    @Override // df9
    public final int d(int i) {
        zp6 zp6Var = this.d;
        if (i == zp6Var.r) {
            return 0;
        }
        if (i == zp6Var.s || i == zp6Var.M || i == zp6Var.T || i == zp6Var.Q) {
            return 1;
        }
        if (i == zp6Var.w) {
            return 2;
        }
        if (i == zp6Var.y) {
            return 3;
        }
        if (i == zp6Var.x || i == zp6Var.K || i == zp6Var.N || i == zp6Var.S || i == zp6Var.U) {
            return 4;
        }
        if (i >= zp6Var.E && i < zp6Var.F) {
            return 5;
        }
        if (i >= zp6Var.I && i < zp6Var.J) {
            return 5;
        }
        if (i == zp6Var.G) {
            return 6;
        }
        if (i == zp6Var.L) {
            return 7;
        }
        if (i == zp6Var.O) {
            return 8;
        }
        if (i == zp6Var.P) {
            return 9;
        }
        if (i == zp6Var.R) {
            return 10;
        }
        if (i < zp6Var.V || i >= zp6Var.W) {
            return i == zp6Var.H ? 11 : 1;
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
    @Override // df9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zf9 zf9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        zp6 zp6Var = this.d;
        ArrayList arrayList = zp6Var.j0;
        long j = zp6Var.f;
        long j2 = zp6Var.n;
        int i3 = zf9Var.f;
        View view = zf9Var.a;
        boolean z = true;
        if (i3 == 1) {
            yk5 yk5Var = (yk5) view;
            if (i == zp6Var.s) {
                if (zp6Var.p0 && j == djc.h(zp6Var.getAccountInstance().a).n) {
                    yk5Var.setText(jh6.M0(2131746249, null));
                    return;
                } else if (j == djc.h(zp6Var.getAccountInstance().a).n) {
                    yk5Var.setText(jh6.M0(2131752369, null));
                    return;
                } else {
                    yk5Var.setText(jh6.M0(2131746978, null));
                    return;
                }
            }
            if (i == zp6Var.M) {
                yk5Var.setText(jh6.M0(2131745668, null));
                return;
            } else if (i == zp6Var.Q) {
                yk5Var.setText(jh6.M0(2131748607, null));
                return;
            } else {
                if (i == zp6Var.T) {
                    yk5Var.setText(jh6.M0(2131748608, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            bb6 bb6Var = (bb6) view;
            bb6Var.setCanEdit(j == djc.h(zp6Var.getAccountInstance().a).n);
            if (zp6Var.p0 && j == djc.h(zp6Var.getAccountInstance().a).n) {
                if (zp6Var.d != null) {
                    bb6Var.setLink("https://t.me/" + ve2.K(zp6Var.c, false));
                    bb6Var.e(0, null, false);
                    bb6Var.b(true);
                    return;
                }
                return;
            }
            bb6Var.b(!zp6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = zp6Var.e;
            if (tL_chatInviteExported2 != null) {
                bb6Var.setLink(tL_chatInviteExported2.link);
                bb6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                bb6Var.setLink(null);
                bb6Var.e(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            l43 l43Var = (l43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = jwb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            hxb.x(l43Var, drawable, i4, null, mode);
            hxb.x(l43Var, drawable2, jwb.k7, null, mode);
            zo2 zo2Var = new zo2(drawable, drawable2);
            String M0 = jh6.M0(2131751672, null);
            boolean z2 = !arrayList.isEmpty();
            l43Var.a.l(M0, false);
            l43Var.b.setImageDrawable(zo2Var);
            l43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = zp6Var.E;
            if (i < i5 || i >= zp6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) zp6Var.k0.get(i - zp6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            wp6 wp6Var = (wp6) view;
            wp6Var.b(tL_chatInviteExported, i - zp6Var.E);
            wp6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                rtb rtbVar = (rtb) view;
                TLRPC.ChatFull N0 = zp6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = zp6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !ve2.V(M02)) {
                    rtbVar.setText(jh6.M0(2131752350, null));
                    break;
                } else {
                    rtbVar.setText(jh6.M0(2131752349, null));
                    break;
                }
                break;
            case 10:
                ip6 ip6Var = (ip6) view;
                if (i != zp6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) zp6Var.n0.get(i - zp6Var.V);
                    TLRPC.User user2 = (TLRPC.User) zp6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != zp6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            ip6Var.c(user, px2.m(0, user.first_name, user.last_name), jh6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = zp6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = zp6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                rtb rtbVar2 = (rtb) view;
                if (i == zp6Var.H) {
                    TLRPC.ChatFull N02 = zp6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = zp6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !ve2.V(M03)) {
                        rtbVar2.setText(jh6.M0(2131752350, null));
                        break;
                    } else {
                        rtbVar2.setText(jh6.M0(2131752349, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        ewb ewbVar;
        ewb ewbVar2;
        zp6 zp6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new yk5(context, 23);
                break;
            case 2:
                bb6 bb6Var = new bb6(this.c, zp6Var, null, true, zp6Var.h);
                bb6Var.setPermanent(true);
                bb6Var.setDelegate(new xp6(this, bb6Var));
                view = bb6Var;
                break;
            case 3:
                ewbVar = ((e) zp6Var).resourceProvider;
                view = new l43(64, ewbVar, context);
                break;
            case 4:
                view = new mka(context, (gp9) null);
                break;
            case 5:
                view = new wp6(zp6Var, context);
                break;
            case 6:
                ao4 ao4Var = new ao4(context, null);
                ao4Var.setIsSingleCell(true);
                ao4Var.setViewType(9);
                ao4Var.x = false;
                view = ao4Var;
                break;
            case 7:
                view = new mka(context, (gp9) null);
                break;
            case 8:
                avb avbVar = new avb(context);
                avbVar.b(jh6.M0(2131751534, null), false);
                hxb.X(avbVar.getTextView(), jwb.p7, null);
                view = avbVar;
                break;
            case 9:
                view = new rtb(context);
                break;
            case 10:
                view = new ip6(this.c, 8, 6, false, null);
                break;
            case 11:
                ewbVar2 = ((e) zp6Var).resourceProvider;
                view = new rtb(context, ewbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new sp6(context), b1f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                hxb.X(textView, jwb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(jh6.M0(zp6Var.h ? 2131746530 : 2131746531, null));
                b6Var.addView(textView, b1f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return xz6.h(view, view, -1, -2);
    }
}
