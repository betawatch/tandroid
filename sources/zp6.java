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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zp6 extends gf9 {
    public final Context c;
    public final /* synthetic */ aq6 d;

    public zp6(aq6 aq6Var, Context context) {
        this.d = aq6Var;
        this.c = context;
    }

    @Override // mf9
    public final void A(ig9 ig9Var) {
        View view = ig9Var.a;
        if (view instanceof jp6) {
            ((jp6) view).a();
        }
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int b = ig9Var.b();
        aq6 aq6Var = this.d;
        if (aq6Var.R == b || aq6Var.y == b) {
            return true;
        }
        if (b >= aq6Var.E && b < aq6Var.F) {
            return true;
        }
        if ((b < aq6Var.I || b >= aq6Var.J) && b != aq6Var.O) {
            return b >= aq6Var.V && b < aq6Var.W;
        }
        return true;
    }

    @Override // mf9
    public final int b() {
        return this.d.Y;
    }

    @Override // mf9
    public final int d(int i) {
        aq6 aq6Var = this.d;
        if (i == aq6Var.r) {
            return 0;
        }
        if (i == aq6Var.s || i == aq6Var.M || i == aq6Var.T || i == aq6Var.Q) {
            return 1;
        }
        if (i == aq6Var.w) {
            return 2;
        }
        if (i == aq6Var.y) {
            return 3;
        }
        if (i == aq6Var.x || i == aq6Var.K || i == aq6Var.N || i == aq6Var.S || i == aq6Var.U) {
            return 4;
        }
        if (i >= aq6Var.E && i < aq6Var.F) {
            return 5;
        }
        if (i >= aq6Var.I && i < aq6Var.J) {
            return 5;
        }
        if (i == aq6Var.G) {
            return 6;
        }
        if (i == aq6Var.L) {
            return 7;
        }
        if (i == aq6Var.O) {
            return 8;
        }
        if (i == aq6Var.P) {
            return 9;
        }
        if (i == aq6Var.R) {
            return 10;
        }
        if (i < aq6Var.V || i >= aq6Var.W) {
            return i == aq6Var.H ? 11 : 1;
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
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        TLRPC.TL_chatInviteExported tL_chatInviteExported;
        int i2;
        TLRPC.User user;
        aq6 aq6Var = this.d;
        ArrayList arrayList = aq6Var.j0;
        long j = aq6Var.f;
        long j2 = aq6Var.n;
        int i3 = ig9Var.f;
        View view = ig9Var.a;
        boolean z = true;
        if (i3 == 1) {
            zk5 zk5Var = (zk5) view;
            if (i == aq6Var.s) {
                if (aq6Var.p0 && j == njc.h(aq6Var.getAccountInstance().a).n) {
                    zk5Var.setText(kh6.M0(2131746257, null));
                    return;
                } else if (j == njc.h(aq6Var.getAccountInstance().a).n) {
                    zk5Var.setText(kh6.M0(2131752368, null));
                    return;
                } else {
                    zk5Var.setText(kh6.M0(2131746986, null));
                    return;
                }
            }
            if (i == aq6Var.M) {
                zk5Var.setText(kh6.M0(2131745676, null));
                return;
            } else if (i == aq6Var.Q) {
                zk5Var.setText(kh6.M0(2131748615, null));
                return;
            } else {
                if (i == aq6Var.T) {
                    zk5Var.setText(kh6.M0(2131748616, null));
                    return;
                }
                return;
            }
        }
        if (i3 == 2) {
            cb6 cb6Var = (cb6) view;
            cb6Var.setCanEdit(j == njc.h(aq6Var.getAccountInstance().a).n);
            if (aq6Var.p0 && j == njc.h(aq6Var.getAccountInstance().a).n) {
                if (aq6Var.d != null) {
                    cb6Var.setLink("https://t.me/" + we2.K(aq6Var.c, false));
                    cb6Var.d(0, null, false);
                    cb6Var.b(true);
                    return;
                }
                return;
            }
            cb6Var.b(!aq6Var.q0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = aq6Var.e;
            if (tL_chatInviteExported2 != null) {
                cb6Var.setLink(tL_chatInviteExported2.link);
                cb6Var.c(tL_chatInviteExported2, j2);
                return;
            } else {
                cb6Var.setLink(null);
                cb6Var.d(0, null, false);
                return;
            }
        }
        if (i3 == 3) {
            n43 n43Var = (n43) view;
            Context context = this.c;
            Drawable drawable = context.getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.poll_add_plus);
            int i4 = nwb.N6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            lxb.x(n43Var, drawable, i4, null, mode);
            lxb.x(n43Var, drawable2, nwb.k7, null, mode);
            zo2 zo2Var = new zo2(drawable, drawable2);
            String M0 = kh6.M0(2131751671, null);
            boolean z2 = !arrayList.isEmpty();
            n43Var.a.l(M0, false);
            n43Var.b.setImageDrawable(zo2Var);
            n43Var.c = z2;
            return;
        }
        if (i3 == 5) {
            int i5 = aq6Var.E;
            if (i < i5 || i >= aq6Var.F) {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) aq6Var.k0.get(i - aq6Var.I);
            } else {
                tL_chatInviteExported = (TLRPC.TL_chatInviteExported) arrayList.get(i - i5);
            }
            xp6 xp6Var = (xp6) view;
            xp6Var.b(tL_chatInviteExported, i - aq6Var.E);
            xp6Var.I = z;
            return;
        }
        switch (i3) {
            case 9:
                wtb wtbVar = (wtb) view;
                TLRPC.ChatFull N0 = aq6Var.getMessagesController().N0(j2);
                TLRPC.Chat M02 = aq6Var.getMessagesController().M0(Long.valueOf(j2));
                if (N0 == null || !N0.paid_media_allowed || !we2.V(M02)) {
                    wtbVar.setText(kh6.M0(2131752349, null));
                    break;
                } else {
                    wtbVar.setText(kh6.M0(2131752348, null));
                    break;
                }
                break;
            case 10:
                jp6 jp6Var = (jp6) view;
                if (i != aq6Var.R) {
                    TLRPC.TL_chatAdminWithInvites tL_chatAdminWithInvites = (TLRPC.TL_chatAdminWithInvites) aq6Var.n0.get(i - aq6Var.V);
                    TLRPC.User user2 = (TLRPC.User) aq6Var.l0.get(Long.valueOf(tL_chatAdminWithInvites.admin_id));
                    int i6 = tL_chatAdminWithInvites.invites_count;
                    if (i != aq6Var.W - 1) {
                        i2 = i6;
                        user = user2;
                        if (user == null) {
                            jp6Var.c(user, sx2.m(0, user.first_name, user.last_name), kh6.G(i2, "InviteLinkCount", new Object[0]), z);
                            break;
                        }
                    } else {
                        i2 = i6;
                        user = user2;
                    }
                } else {
                    user = aq6Var.getMessagesController().X1(Long.valueOf(j));
                    i2 = aq6Var.g0;
                }
                z = false;
                if (user == null) {
                }
                break;
            case 11:
                wtb wtbVar2 = (wtb) view;
                if (i == aq6Var.H) {
                    TLRPC.ChatFull N02 = aq6Var.getMessagesController().N0(j2);
                    TLRPC.Chat M03 = aq6Var.getMessagesController().M0(Long.valueOf(j2));
                    if (N02 == null || !N02.paid_media_allowed || !we2.V(M03)) {
                        wtbVar2.setText(kh6.M0(2131752349, null));
                        break;
                    } else {
                        wtbVar2.setText(kh6.M0(2131752348, null));
                        break;
                    }
                }
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        iwb iwbVar;
        iwb iwbVar2;
        aq6 aq6Var = this.d;
        Context context = this.c;
        switch (i) {
            case 1:
                view = new zk5(context, 23);
                break;
            case 2:
                cb6 cb6Var = new cb6(this.c, aq6Var, null, true, aq6Var.h);
                cb6Var.setPermanent(true);
                cb6Var.setDelegate(new yp6(this, cb6Var));
                view = cb6Var;
                break;
            case 3:
                iwbVar = ((e) aq6Var).resourceProvider;
                view = new n43(64, iwbVar, context);
                break;
            case 4:
                view = new ska(context, (op9) null);
                break;
            case 5:
                view = new xp6(aq6Var, context);
                break;
            case 6:
                bo4 bo4Var = new bo4(context, null);
                bo4Var.setIsSingleCell(true);
                bo4Var.setViewType(9);
                bo4Var.x = false;
                view = bo4Var;
                break;
            case 7:
                view = new ska(context, (op9) null);
                break;
            case 8:
                evb evbVar = new evb(context);
                evbVar.b(kh6.M0(2131751533, null), false);
                lxb.X(evbVar.getTextView(), nwb.p7, null);
                view = evbVar;
                break;
            case 9:
                view = new wtb(context);
                break;
            case 10:
                view = new jp6(this.c, 8, 6, false, null);
                break;
            case 11:
                iwbVar2 = ((e) aq6Var).resourceProvider;
                view = new wtb(context, iwbVar2);
                break;
            default:
                FrameLayout b6Var = new b6(context, (byte) 20);
                b6Var.addView(new tp6(context), k1f.d(-2, -2.0f, 49, 0.0f, 10.0f, 0.0f, 0.0f));
                TextView textView = new TextView(context);
                lxb.X(textView, nwb.g9, null);
                textView.setTextSize(1, 14.0f);
                textView.setGravity(17);
                textView.setText(kh6.M0(aq6Var.h ? 2131746538 : 2131746539, null));
                b6Var.addView(textView, k1f.d(-1, -2.0f, 51, 52.0f, 143.0f, 52.0f, 18.0f));
                b6Var.setTag(-33024);
                view = b6Var;
                break;
        }
        return j07.h(view, view, -1, -2);
    }
}
