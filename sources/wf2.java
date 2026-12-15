// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wf2 extends cg9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ xf2 e;

    public wf2(xf2 xf2Var, Context context) {
        this.e = xf2Var;
        if (xf2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        TLRPC.Chat chat;
        int i = eh9Var.f;
        xf2 xf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = xf2Var.Q;
        int i2 = xf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = xf2Var.O;
        if (!xf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !xf2Var.L)) || i != 4 || eh9Var.b() != xf2Var.f0)) {
            if (!xf2Var.J) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = eh9Var.b();
                if (b == xf2Var.X) {
                    if (!tL_chatAdminRights.add_admins && ((chat = xf2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !xf2Var.L) {
                        return false;
                    }
                    if (b == xf2Var.Y) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !xf2Var.F) {
                            return false;
                        }
                    } else {
                        if (b == xf2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == xf2Var.a0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == xf2Var.b0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == xf2Var.c0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == xf2Var.d0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == xf2Var.L0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == xf2Var.e0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == xf2Var.f0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == xf2Var.g0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == xf2Var.h0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == xf2Var.i0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == xf2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == xf2Var.n0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == xf2Var.V0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == xf2Var.W0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == xf2Var.X0) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == xf2Var.o0) {
                                return tL_chatAdminRights.manage_linked_peers;
                            }
                        }
                    }
                }
            }
            if (i == 3 || i == 1 || i == 5 || i == 8 || i == 11) {
                return false;
            }
        }
        return true;
    }

    @Override // ig9
    public final int b() {
        return this.e.W;
    }

    @Override // ig9
    public final long c(int i) {
        xf2 xf2Var = this.e;
        if (xf2Var.E != 2) {
            return -1L;
        }
        if (i == xf2Var.X) {
            return 1L;
        }
        if (i == xf2Var.Y) {
            return 2L;
        }
        if (i == xf2Var.Z) {
            return 3L;
        }
        if (i == xf2Var.c0) {
            return 4L;
        }
        if (i == xf2Var.d0) {
            return 5L;
        }
        if (i == xf2Var.e0) {
            return 6L;
        }
        if (i == xf2Var.f0) {
            return 7L;
        }
        if (i == xf2Var.g0) {
            return 8L;
        }
        if (i == xf2Var.h0) {
            return 9L;
        }
        if (i == xf2Var.i0) {
            return 10L;
        }
        if (i == xf2Var.p0) {
            return 11L;
        }
        if (i == xf2Var.q0) {
            return 12L;
        }
        if (i == xf2Var.r0) {
            return 13L;
        }
        if (i == xf2Var.s0) {
            return 14L;
        }
        if (i == xf2Var.t0) {
            return 15L;
        }
        if (i == xf2Var.u0) {
            return 16L;
        }
        if (i == xf2Var.v0) {
            return 17L;
        }
        if (i == xf2Var.w0) {
            return 18L;
        }
        if (i == xf2Var.x0) {
            return 19L;
        }
        if (i == xf2Var.z0) {
            return 20L;
        }
        if (i == xf2Var.C0) {
            return 21L;
        }
        if (i == xf2Var.I0) {
            return 22L;
        }
        if (i == xf2Var.J0) {
            return 23L;
        }
        if (i == xf2Var.K0) {
            return 24L;
        }
        if (i == xf2Var.L0) {
            return 25L;
        }
        if (i == xf2Var.M0) {
            return 26L;
        }
        if (i == xf2Var.N0) {
            return 27L;
        }
        if (i == xf2Var.y0) {
            return 28L;
        }
        if (i == xf2Var.n0) {
            return 29L;
        }
        if (i == xf2Var.D0) {
            return 30L;
        }
        if (i == xf2Var.F0) {
            return 31L;
        }
        if (i == xf2Var.E0) {
            return 32L;
        }
        if (i == xf2Var.G0) {
            return 33L;
        }
        if (i == xf2Var.H0) {
            return 34L;
        }
        if (i == xf2Var.A0) {
            return 35L;
        }
        if (i == xf2Var.O0) {
            return 36L;
        }
        if (i == xf2Var.Q0) {
            return 37L;
        }
        if (i == xf2Var.R0) {
            return 38L;
        }
        if (i == xf2Var.S0) {
            return 39L;
        }
        if (i == xf2Var.T0) {
            return 40L;
        }
        if (i == xf2Var.V0) {
            return 41L;
        }
        if (i == xf2Var.W0) {
            return 42L;
        }
        if (i == xf2Var.X0) {
            return 43L;
        }
        if (i == xf2Var.a0) {
            return 44L;
        }
        if (i == xf2Var.j0) {
            return 45L;
        }
        if (i == xf2Var.k0) {
            return 46L;
        }
        if (i == xf2Var.l0) {
            return 47L;
        }
        if (i == xf2Var.m0) {
            return 48L;
        }
        if (i == xf2Var.o0) {
            return 49L;
        }
        return i == xf2Var.b0 ? 50L : 0L;
    }

    @Override // ig9
    public final int d(int i) {
        xf2 xf2Var = this.e;
        if (i == xf2Var.I0 || i == xf2Var.K0 || i == xf2Var.J0 || i == xf2Var.C0 || i == xf2Var.D0 || i == xf2Var.F0 || i == xf2Var.E0 || i == xf2Var.H0 || i == xf2Var.G0 || i == xf2Var.k0 || i == xf2Var.Q0 || i == xf2Var.R0 || i == xf2Var.S0 || i == xf2Var.V0 || i == xf2Var.W0 || i == xf2Var.X0) {
            return 10;
        }
        if (i == xf2Var.A0 || i == xf2Var.O0 || i == xf2Var.T0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == xf2Var.p0 || i == xf2Var.r0 || i == xf2Var.M0 || i == xf2Var.t0) {
            return 5;
        }
        if (i == 2 || i == xf2Var.v0) {
            return 3;
        }
        if (i == xf2Var.Y || i == xf2Var.Z || i == xf2Var.a0 || i == xf2Var.c0 || i == xf2Var.d0 || i == xf2Var.e0 || i == xf2Var.g0 || i == xf2Var.h0 || i == xf2Var.i0 || i == xf2Var.j0 || i == xf2Var.z0 || i == xf2Var.f0 || i == xf2Var.L0 || i == xf2Var.X || i == xf2Var.n0 || i == xf2Var.l0 || i == xf2Var.o0 || i == xf2Var.b0) {
            return 4;
        }
        if (i == xf2Var.s0 || i == xf2Var.x0 || i == xf2Var.m0) {
            return 1;
        }
        if (i == xf2Var.N0) {
            return 6;
        }
        if (i == xf2Var.w0) {
            return 11;
        }
        return i == xf2Var.y0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // ig9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(eh9 eh9Var, int i) {
        int i2;
        boolean z;
        xf2 xf2Var = this.e;
        boolean z2 = xf2Var.V;
        boolean z3 = xf2Var.G;
        boolean z4 = xf2Var.F;
        TLRPC.User user = xf2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = xf2Var.O;
        int i3 = xf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = xf2Var.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = xf2Var.Q;
        int i4 = eh9Var.f;
        View view = eh9Var.a;
        switch (i4) {
            case 0:
                ((zkc) view).a(i3 == 2 ? hi6.L0(2131753143) : null, user);
                break;
            case 1:
                mvb mvbVar = (mvb) view;
                if (i != xf2Var.m0) {
                    if (i != xf2Var.s0) {
                        if (i == xf2Var.x0) {
                            mvbVar.setText(i3 == 0 ? hi6.Z(2131751265, (rlc.D(user) && xf2Var.x.creator) ? hi6.L0(2131752391) : hi6.L0(2131752489)) : hi6.Z(2131751235, rlc.r(user)));
                            break;
                        }
                    } else {
                        mvbVar.setText(hi6.L0(2131751284));
                        break;
                    }
                } else {
                    mvbVar.setText(hi6.L0(2131751268));
                    break;
                }
                break;
            case 2:
                uwb uwbVar = (uwb) view;
                if (i != xf2Var.q0) {
                    if (i == xf2Var.u0) {
                        TextView textView = uwbVar.getTextView();
                        int i5 = cyb.A6;
                        ezb.X(textView, i5, null);
                        uwbVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            uwbVar.b(hi6.L0(2131751274), false);
                            break;
                        } else {
                            uwbVar.b(hi6.L0(2131751281), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = uwbVar.getTextView();
                    int i6 = cyb.j7;
                    ezb.X(textView2, i6, null);
                    uwbVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            uwbVar.b(hi6.L0(2131743282), false);
                            break;
                        }
                    } else {
                        uwbVar.b(hi6.L0(2131751264), false);
                        break;
                    }
                }
                break;
            case 3:
                vl5 vl5Var = (vl5) view;
                if (i != 2) {
                    if (i == xf2Var.v0) {
                        vl5Var.setText(hi6.L0(2131751266));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            vl5Var.setText(hi6.L0(2131743281));
                            break;
                        }
                    } else {
                        vl5Var.setText(hi6.L0(2131751248));
                        break;
                    }
                } else {
                    vl5Var.setText(hi6.L0(2131752964));
                    break;
                }
                break;
            case 4:
            case 9:
                final zub zubVar = (zub) view;
                boolean z5 = i3 != 2 || xf2Var.L;
                TLRPC.Chat chat = xf2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == xf2Var.A0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = xf2Var.P;
                    int i7 = (tL_chatBannedRights2.send_photos || tL_chatBannedRights.send_photos) ? 0 : 1;
                    if (!tL_chatBannedRights2.send_videos && !tL_chatBannedRights.send_videos) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_stickers && !tL_chatBannedRights.send_stickers) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_audios && !tL_chatBannedRights.send_audios) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_docs && !tL_chatBannedRights.send_docs) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_voices && !tL_chatBannedRights.send_voices) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_roundvideos && !tL_chatBannedRights.send_roundvideos) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.embed_links && !tL_chatBannedRights.embed_links && !tL_chatBannedRights2.send_plain && !tL_chatBannedRights.send_plain) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_polls && !tL_chatBannedRights.send_polls) {
                        i7++;
                    }
                    if (!tL_chatBannedRights2.send_reactions && !tL_chatBannedRights.send_reactions) {
                        i7++;
                    }
                    zubVar.d(hi6.M0(2131743248, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    zubVar.a(new Runnable(this) { // from class: vf2
                        public final /* synthetic */ wf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            zub zubVar2 = zubVar;
                            wf2 wf2Var = this.b;
                            switch (b2) {
                                case 0:
                                    xf2 xf2Var2 = wf2Var.e;
                                    if (zubVar2.isEnabled()) {
                                        if (!xf2Var2.c0()) {
                                            boolean z7 = zubVar2.d.h;
                                            zubVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = xf2Var2.P;
                                            tL_chatBannedRights3.send_media = z7;
                                            tL_chatBannedRights3.send_photos = z7;
                                            tL_chatBannedRights3.send_videos = z7;
                                            tL_chatBannedRights3.send_stickers = z7;
                                            tL_chatBannedRights3.send_gifs = z7;
                                            tL_chatBannedRights3.send_games = z7;
                                            tL_chatBannedRights3.send_inline = z7;
                                            tL_chatBannedRights3.send_audios = z7;
                                            tL_chatBannedRights3.send_docs = z7;
                                            tL_chatBannedRights3.send_voices = z7;
                                            tL_chatBannedRights3.send_roundvideos = z7;
                                            tL_chatBannedRights3.embed_links = z7;
                                            tL_chatBannedRights3.send_polls = z7;
                                            tL_chatBannedRights3.send_reactions = z7;
                                            bm.Y3(xf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xf2Var2.getParentActivity());
                                            String M0 = hi6.M0(2131743277, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = hi6.M0(2131743275, null);
                                            alertDialog$Builder.j(hi6.M0(2131747473, null), null);
                                            deVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (zubVar2.isEnabled()) {
                                        boolean z8 = zubVar2.d.h;
                                        zubVar2.setChecked(z8);
                                        xf2 xf2Var3 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = xf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        bm.Y3(xf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (zubVar2.isEnabled()) {
                                        boolean z10 = zubVar2.d.h;
                                        zubVar2.setChecked(z10);
                                        xf2 xf2Var4 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = xf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        bm.Y3(xf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ds1.q(i7, "/10"), !xf2Var.B0);
                    zubVar.setIcon(xf2Var.c0() ? R.drawable.permission_locked : 0);
                } else if (i == xf2Var.O0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    zubVar.d(hi6.M0(2131752348, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    zubVar.a(new Runnable(this) { // from class: vf2
                        public final /* synthetic */ wf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            zub zubVar2 = zubVar;
                            wf2 wf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    xf2 xf2Var2 = wf2Var.e;
                                    if (zubVar2.isEnabled()) {
                                        if (!xf2Var2.c0()) {
                                            boolean z7 = zubVar2.d.h;
                                            zubVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = xf2Var2.P;
                                            tL_chatBannedRights3.send_media = z7;
                                            tL_chatBannedRights3.send_photos = z7;
                                            tL_chatBannedRights3.send_videos = z7;
                                            tL_chatBannedRights3.send_stickers = z7;
                                            tL_chatBannedRights3.send_gifs = z7;
                                            tL_chatBannedRights3.send_games = z7;
                                            tL_chatBannedRights3.send_inline = z7;
                                            tL_chatBannedRights3.send_audios = z7;
                                            tL_chatBannedRights3.send_docs = z7;
                                            tL_chatBannedRights3.send_voices = z7;
                                            tL_chatBannedRights3.send_roundvideos = z7;
                                            tL_chatBannedRights3.embed_links = z7;
                                            tL_chatBannedRights3.send_polls = z7;
                                            tL_chatBannedRights3.send_reactions = z7;
                                            bm.Y3(xf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xf2Var2.getParentActivity());
                                            String M0 = hi6.M0(2131743277, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = hi6.M0(2131743275, null);
                                            alertDialog$Builder.j(hi6.M0(2131747473, null), null);
                                            deVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (zubVar2.isEnabled()) {
                                        boolean z8 = zubVar2.d.h;
                                        zubVar2.setChecked(z8);
                                        xf2 xf2Var3 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = xf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        bm.Y3(xf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (zubVar2.isEnabled()) {
                                        boolean z10 = zubVar2.d.h;
                                        zubVar2.setChecked(z10);
                                        xf2 xf2Var4 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = xf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        bm.Y3(xf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ds1.q(i9, "/3"), !xf2Var.P0);
                } else if (i == xf2Var.T0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    zubVar.d(hi6.L0(2131752347), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    zubVar.a(new Runnable(this) { // from class: vf2
                        public final /* synthetic */ wf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            zub zubVar2 = zubVar;
                            wf2 wf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    xf2 xf2Var2 = wf2Var.e;
                                    if (zubVar2.isEnabled()) {
                                        if (!xf2Var2.c0()) {
                                            boolean z7 = zubVar2.d.h;
                                            zubVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = xf2Var2.P;
                                            tL_chatBannedRights3.send_media = z7;
                                            tL_chatBannedRights3.send_photos = z7;
                                            tL_chatBannedRights3.send_videos = z7;
                                            tL_chatBannedRights3.send_stickers = z7;
                                            tL_chatBannedRights3.send_gifs = z7;
                                            tL_chatBannedRights3.send_games = z7;
                                            tL_chatBannedRights3.send_inline = z7;
                                            tL_chatBannedRights3.send_audios = z7;
                                            tL_chatBannedRights3.send_docs = z7;
                                            tL_chatBannedRights3.send_voices = z7;
                                            tL_chatBannedRights3.send_roundvideos = z7;
                                            tL_chatBannedRights3.embed_links = z7;
                                            tL_chatBannedRights3.send_polls = z7;
                                            tL_chatBannedRights3.send_reactions = z7;
                                            bm.Y3(xf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xf2Var2.getParentActivity());
                                            String M0 = hi6.M0(2131743277, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = hi6.M0(2131743275, null);
                                            alertDialog$Builder.j(hi6.M0(2131747473, null), null);
                                            deVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (zubVar2.isEnabled()) {
                                        boolean z8 = zubVar2.d.h;
                                        zubVar2.setChecked(z8);
                                        xf2 xf2Var3 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = xf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        bm.Y3(xf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (zubVar2.isEnabled()) {
                                        boolean z10 = zubVar2.d.h;
                                        zubVar2.setChecked(z10);
                                        xf2 xf2Var4 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = xf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        bm.Y3(xf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, ds1.q(i11, "/3"), !xf2Var.U0);
                } else if (i == xf2Var.X) {
                    zubVar.c(hi6.L0(2131748414), xf2Var.L, true);
                    zubVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == xf2Var.Y) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            zubVar.c(hi6.L0(2131751926), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            zubVar.c(hi6.L0(2131751283), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            zubVar.c(hi6.L0(2131751282), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            zubVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == xf2Var.z0) {
                            zubVar.setEnabled((xf2Var.P.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        zubVar.c(hi6.L0(z3 ? 2131751926 : 2131743274), (xf2Var.P.change_info || tL_chatBannedRights.change_info) ? false : true, xf2Var.n0 != -1);
                        zubVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == xf2Var.Z) {
                    zubVar.c(hi6.L0(2131751271), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        zubVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.b0) {
                    if (rlc.v(user)) {
                        zubVar.c(hi6.L0(z4 ? 2131751286 : 2131751285), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        zubVar.c(hi6.L0(2131751249), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        zubVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.a0) {
                    zubVar.c(hi6.L0(2131751273), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        zubVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.c0) {
                    zubVar.c(hi6.L0(2131751278), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        zubVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.d0) {
                    if (z4) {
                        zubVar.c(hi6.L0(2131751280), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        zubVar.c(hi6.L0(2131751275), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        zubVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.e0) {
                    zubVar.c(hi6.L0(2131751290), z5 && tL_chatAdminRights2.add_admins, (xf2Var.g0 != -1 && z4) || xf2Var.f0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        zubVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.f0) {
                    zubVar.c(hi6.L0(2131751262), z5 && tL_chatAdminRights2.anonymous, xf2Var.n0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        zubVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.l0) {
                    String L0 = hi6.L0(2131751269);
                    TLRPC.ChatFull chatFull = xf2Var.y;
                    if (chatFull != null && user != null) {
                        if ((xf2Var.r ? xf2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            zubVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                zubVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    zubVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.g0) {
                    zubVar.c(hi6.L0(z3 ? 2131751927 : 2131751287), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        zubVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.o0) {
                    zubVar.c(hi6.L0(2131751925), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        zubVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.L0) {
                    zubVar.c(hi6.L0(2131744461), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        zubVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.n0) {
                    if (i3 == 0) {
                        zubVar.c(hi6.L0(2131748410), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        zubVar.c(hi6.L0(2131751659), (xf2Var.P.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        zubVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            zubVar.c(hi6.L0(2131748410), z5 && tL_chatAdminRights2.manage_topics, z2);
                            zubVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == xf2Var.h0) {
                    if (i3 == 0) {
                        if (bf2.P(3, chat)) {
                            zubVar.c(hi6.L0(2131751289), tL_chatAdminRights2.invite_users, true);
                        } else {
                            zubVar.c(hi6.L0(2131751288), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        zubVar.c(hi6.L0(2131743269), (xf2Var.P.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        zubVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            zubVar.c(hi6.L0(2131751288), z5 && tL_chatAdminRights2.invite_users, true);
                            zubVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == xf2Var.i0) {
                    if (i3 == 0 || i3 == 2) {
                        zubVar.c(hi6.L0(2131751272), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            zubVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        zubVar.c(hi6.L0(2131743250), (xf2Var.P.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        zubVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == xf2Var.j0) {
                    if (i3 == 0 || i3 == 2) {
                        zubVar.c(hi6.L0(2131751276), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            zubVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        zubVar.c(hi6.L0(2131743271), (xf2Var.P.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        zubVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == xf2Var.z0) {
                    zubVar.c(hi6.L0(2131743249), (xf2Var.P.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    zubVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                zla zlaVar = (zla) view;
                if (i3 != 2 || (i != xf2Var.p0 && i != xf2Var.x0)) {
                    zlaVar.setAlpha(1.0f);
                    break;
                } else {
                    zlaVar.setAlpha(xf2Var.K);
                    break;
                }
                break;
            case 6:
                gvb gvbVar = (gvb) view;
                if (i == xf2Var.N0) {
                    int i12 = xf2Var.P.until_date;
                    gvbVar.c(hi6.M0(2131743272, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? hi6.M0(2131743242, null) : hi6.v(xf2Var.P.until_date), false);
                    break;
                }
                break;
            case 7:
                tq8 tq8Var = (tq8) view;
                String M0 = (rlc.D(user) && xf2Var.x.creator) ? hi6.M0(2131752391, null) : hi6.M0(2131752489, null);
                this.d = true;
                tq8Var.getTextView().setEnabled(xf2Var.J || xf2Var.x.creator);
                tq8Var.getTextView().setSingleLine(true);
                tq8Var.getTextView().setImeOptions(6);
                tq8Var.o(xf2Var.T, M0, false);
                this.d = false;
                break;
            case 10:
                dj2 dj2Var = (dj2) view;
                boolean z7 = dj2Var.getTag() != null && ((Integer) dj2Var.getTag()).intValue() == i;
                dj2Var.setTag(Integer.valueOf(i));
                if (i != xf2Var.I0) {
                    if (i != xf2Var.K0) {
                        if (i != xf2Var.J0) {
                            if (i != xf2Var.C0) {
                                if (i != xf2Var.D0) {
                                    if (i != xf2Var.k0) {
                                        if (i != xf2Var.E0) {
                                            if (i != xf2Var.F0) {
                                                if (i != xf2Var.G0) {
                                                    if (i != xf2Var.H0) {
                                                        if (i != xf2Var.Q0) {
                                                            if (i != xf2Var.R0) {
                                                                if (i != xf2Var.S0) {
                                                                    if (i != xf2Var.V0) {
                                                                        if (i != xf2Var.W0) {
                                                                            if (i == xf2Var.X0) {
                                                                                dj2Var.e(hi6.M0(2131751279, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            dj2Var.e(hi6.M0(2131751277, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        dj2Var.e(hi6.M0(2131751270, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    dj2Var.e(hi6.M0(2131751280, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                dj2Var.e(hi6.M0(2131751278, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            dj2Var.e(hi6.M0(2131751271, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        dj2Var.e(hi6.M0(2131745240, null), "", (xf2Var.P.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        dj2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    dj2Var.e(hi6.M0(2131745237, null), "", (xf2Var.P.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    dj2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                dj2Var.e(hi6.M0(2131745243, null), "", (xf2Var.P.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                dj2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            dj2Var.e(hi6.M0(2131745242, null), "", (xf2Var.P.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            dj2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        dj2Var.e(hi6.M0(2131743245, null), "", (xf2Var.P.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        dj2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    dj2Var.e(hi6.M0(2131745238, null), "", (xf2Var.P.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    dj2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                dj2Var.e(hi6.M0(2131745241, null), "", (xf2Var.P.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                dj2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            dj2Var.e(hi6.M0(2131745236, null), "", (xf2Var.P.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            dj2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = hi6.M0(2131743270, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = xf2Var.P;
                        dj2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        dj2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    dj2Var.e(hi6.M0(2131745239, null), "", (xf2Var.P.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    dj2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((ttb) view).a(xf2Var.w, xf2Var.T, i3 == 0, false, new ah2(this, (byte) 23));
                break;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        View zkcVar;
        View vl5Var;
        int i2;
        yxb yxbVar;
        Context context = this.c;
        xf2 xf2Var = this.e;
        switch (i) {
            case 0:
                zkcVar = new zkc(context, null);
                ezb.h(cyb.X5, null, zkcVar);
                break;
            case 1:
                zkcVar = new mvb(context);
                break;
            case 2:
            default:
                zkcVar = new uwb(context);
                ezb.h(cyb.X5, null, zkcVar);
                break;
            case 3:
                vl5Var = new vl5(this.c, cyb.F6, 21, 15, true, null);
                ezb.h(cyb.X5, null, vl5Var);
                zkcVar = vl5Var;
                break;
            case 4:
            case 9:
                zkcVar = new zub(context);
                ezb.h(cyb.X5, null, zkcVar);
                break;
            case 5:
                zkcVar = new zla(context, (ps9) null);
                break;
            case 6:
                zkcVar = new gvb(null, context, false);
                ezb.h(cyb.X5, null, zkcVar);
                break;
            case 7:
                tq8 tq8Var = new tq8(context, 0, null, null);
                ezb.h(cyb.X5, null, tq8Var);
                tq8Var.c(new d7(this, (byte) 11));
                zkcVar = tq8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                xf2Var.d = frameLayout;
                int i3 = cyb.U6;
                ezb.h(i3, null, frameLayout);
                xf2Var.e = new FrameLayout(context);
                jo joVar = new jo(context, true, false, false);
                xf2Var.f = joVar;
                joVar.setTypeface(bm.o());
                xf2Var.f.setTextColor(-1);
                xf2Var.f.setTextSize(bm.M(14.0f));
                xf2Var.f.setGravity(17);
                jo joVar2 = xf2Var.f;
                StringBuilder sb = new StringBuilder(hi6.M0(2131754452, null));
                sb.append(" ");
                sb.append(hi6.M0(xf2Var.L ? 2131754451 : 2131754450, null));
                joVar2.setText(sb.toString());
                xf2Var.e.addView(xf2Var.f, h3f.e(-2, -2, 17));
                xf2Var.e.setBackground(uxb.f(cyb.xi, 4.0f));
                xf2Var.e.setOnClickListener(new x81(this, (byte) 15));
                xf2Var.d.addView(xf2Var.e, h3f.d(-1, 48.0f, rv7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                xf2Var.d.setLayoutParams(new qg9(-1, -2));
                View view = new View(context);
                ezb.h(i3, null, view);
                xf2Var.d.setClipChildren(false);
                xf2Var.d.setClipToPadding(false);
                xf2Var.d.addView(view, h3f.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                zkcVar = xf2Var.d;
                break;
            case 10:
                dj2 dj2Var = new dj2(this.c, 4, 21, false, xf2Var.getResourceProvider());
                dj2Var.setPad(1);
                dj2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                dj2Var.getCheckBoxRound().b(cyb.P6, cyb.a7, cyb.e7);
                dj2Var.setEnabled(true);
                ezb.h(cyb.X5, null, dj2Var);
                zkcVar = dj2Var;
                break;
            case 11:
                i2 = ((e) xf2Var).currentAccount;
                long j = -xf2Var.s;
                yxbVar = ((e) xf2Var).resourceProvider;
                vl5Var = new ttb(i2, j, yxbVar, this.c);
                zkcVar = vl5Var;
                break;
        }
        return new nf9(zkcVar);
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        int b = eh9Var.b();
        xf2 xf2Var = this.e;
        if (b == xf2Var.v0) {
            xf2Var.s0(eh9Var.a);
        }
    }

    @Override // ig9
    public final void z(eh9 eh9Var) {
        int b = eh9Var.b();
        xf2 xf2Var = this.e;
        if (b != xf2Var.w0 || xf2Var.getParentActivity() == null) {
            return;
        }
        bm.w1(xf2Var.getParentActivity().getCurrentFocus());
    }
}
