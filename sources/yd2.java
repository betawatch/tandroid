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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yd2 extends qa9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ zd2 e;

    public yd2(zd2 zd2Var, Context context) {
        this.e = zd2Var;
        if (zd2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        TLRPC.Chat chat;
        int i = ub9Var.f;
        zd2 zd2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = zd2Var.Q;
        int i2 = zd2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = zd2Var.O;
        if (!zd2Var.x.creator || ((i2 != 0 && (i2 != 2 || !zd2Var.L)) || i != 4 || ub9Var.b() != zd2Var.f0)) {
            if (!zd2Var.J) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = ub9Var.b();
                if (b == zd2Var.X) {
                    if (!tL_chatAdminRights.add_admins && ((chat = zd2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !zd2Var.L) {
                        return false;
                    }
                    if (b == zd2Var.Y) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !zd2Var.F) {
                            return false;
                        }
                    } else {
                        if (b == zd2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == zd2Var.a0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == zd2Var.b0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == zd2Var.c0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == zd2Var.d0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == zd2Var.L0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == zd2Var.e0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == zd2Var.f0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == zd2Var.g0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == zd2Var.h0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == zd2Var.i0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == zd2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == zd2Var.n0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == zd2Var.V0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == zd2Var.W0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == zd2Var.X0) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == zd2Var.o0) {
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

    @Override // xa9
    public final int b() {
        return this.e.W;
    }

    @Override // xa9
    public final long c(int i) {
        zd2 zd2Var = this.e;
        if (zd2Var.E != 2) {
            return -1L;
        }
        if (i == zd2Var.X) {
            return 1L;
        }
        if (i == zd2Var.Y) {
            return 2L;
        }
        if (i == zd2Var.Z) {
            return 3L;
        }
        if (i == zd2Var.c0) {
            return 4L;
        }
        if (i == zd2Var.d0) {
            return 5L;
        }
        if (i == zd2Var.e0) {
            return 6L;
        }
        if (i == zd2Var.f0) {
            return 7L;
        }
        if (i == zd2Var.g0) {
            return 8L;
        }
        if (i == zd2Var.h0) {
            return 9L;
        }
        if (i == zd2Var.i0) {
            return 10L;
        }
        if (i == zd2Var.p0) {
            return 11L;
        }
        if (i == zd2Var.q0) {
            return 12L;
        }
        if (i == zd2Var.r0) {
            return 13L;
        }
        if (i == zd2Var.s0) {
            return 14L;
        }
        if (i == zd2Var.t0) {
            return 15L;
        }
        if (i == zd2Var.u0) {
            return 16L;
        }
        if (i == zd2Var.v0) {
            return 17L;
        }
        if (i == zd2Var.w0) {
            return 18L;
        }
        if (i == zd2Var.x0) {
            return 19L;
        }
        if (i == zd2Var.z0) {
            return 20L;
        }
        if (i == zd2Var.C0) {
            return 21L;
        }
        if (i == zd2Var.I0) {
            return 22L;
        }
        if (i == zd2Var.J0) {
            return 23L;
        }
        if (i == zd2Var.K0) {
            return 24L;
        }
        if (i == zd2Var.L0) {
            return 25L;
        }
        if (i == zd2Var.M0) {
            return 26L;
        }
        if (i == zd2Var.N0) {
            return 27L;
        }
        if (i == zd2Var.y0) {
            return 28L;
        }
        if (i == zd2Var.n0) {
            return 29L;
        }
        if (i == zd2Var.D0) {
            return 30L;
        }
        if (i == zd2Var.F0) {
            return 31L;
        }
        if (i == zd2Var.E0) {
            return 32L;
        }
        if (i == zd2Var.G0) {
            return 33L;
        }
        if (i == zd2Var.H0) {
            return 34L;
        }
        if (i == zd2Var.A0) {
            return 35L;
        }
        if (i == zd2Var.O0) {
            return 36L;
        }
        if (i == zd2Var.Q0) {
            return 37L;
        }
        if (i == zd2Var.R0) {
            return 38L;
        }
        if (i == zd2Var.S0) {
            return 39L;
        }
        if (i == zd2Var.T0) {
            return 40L;
        }
        if (i == zd2Var.V0) {
            return 41L;
        }
        if (i == zd2Var.W0) {
            return 42L;
        }
        if (i == zd2Var.X0) {
            return 43L;
        }
        if (i == zd2Var.a0) {
            return 44L;
        }
        if (i == zd2Var.j0) {
            return 45L;
        }
        if (i == zd2Var.k0) {
            return 46L;
        }
        if (i == zd2Var.l0) {
            return 47L;
        }
        if (i == zd2Var.m0) {
            return 48L;
        }
        if (i == zd2Var.o0) {
            return 49L;
        }
        return i == zd2Var.b0 ? 50L : 0L;
    }

    @Override // xa9
    public final int d(int i) {
        zd2 zd2Var = this.e;
        if (i == zd2Var.I0 || i == zd2Var.K0 || i == zd2Var.J0 || i == zd2Var.C0 || i == zd2Var.D0 || i == zd2Var.F0 || i == zd2Var.E0 || i == zd2Var.H0 || i == zd2Var.G0 || i == zd2Var.k0 || i == zd2Var.Q0 || i == zd2Var.R0 || i == zd2Var.S0 || i == zd2Var.V0 || i == zd2Var.W0 || i == zd2Var.X0) {
            return 10;
        }
        if (i == zd2Var.A0 || i == zd2Var.O0 || i == zd2Var.T0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == zd2Var.p0 || i == zd2Var.r0 || i == zd2Var.M0 || i == zd2Var.t0) {
            return 5;
        }
        if (i == 2 || i == zd2Var.v0) {
            return 3;
        }
        if (i == zd2Var.Y || i == zd2Var.Z || i == zd2Var.a0 || i == zd2Var.c0 || i == zd2Var.d0 || i == zd2Var.e0 || i == zd2Var.g0 || i == zd2Var.h0 || i == zd2Var.i0 || i == zd2Var.j0 || i == zd2Var.z0 || i == zd2Var.f0 || i == zd2Var.L0 || i == zd2Var.X || i == zd2Var.n0 || i == zd2Var.l0 || i == zd2Var.o0 || i == zd2Var.b0) {
            return 4;
        }
        if (i == zd2Var.s0 || i == zd2Var.x0 || i == zd2Var.m0) {
            return 1;
        }
        if (i == zd2Var.N0) {
            return 6;
        }
        if (i == zd2Var.w0) {
            return 11;
        }
        return i == zd2Var.y0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        int i2;
        boolean z;
        zd2 zd2Var = this.e;
        boolean z2 = zd2Var.V;
        boolean z3 = zd2Var.G;
        boolean z4 = zd2Var.F;
        TLRPC.User user = zd2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = zd2Var.O;
        int i3 = zd2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = zd2Var.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = zd2Var.Q;
        int i4 = ub9Var.f;
        View view = ub9Var.a;
        switch (i4) {
            case 0:
                ((sec) view).a(i3 == 2 ? xd6.L0(2131753141) : null, user);
                break;
            case 1:
                fpb fpbVar = (fpb) view;
                if (i != zd2Var.m0) {
                    if (i != zd2Var.s0) {
                        if (i == zd2Var.x0) {
                            fpbVar.setText(i3 == 0 ? xd6.Z(2131751263, (jfc.D(user) && zd2Var.x.creator) ? xd6.L0(2131752389) : xd6.L0(2131752487)) : xd6.Z(2131751233, jfc.r(user)));
                            break;
                        }
                    } else {
                        fpbVar.setText(xd6.L0(2131751282));
                        break;
                    }
                } else {
                    fpbVar.setText(xd6.L0(2131751266));
                    break;
                }
                break;
            case 2:
                oqb oqbVar = (oqb) view;
                if (i != zd2Var.q0) {
                    if (i == zd2Var.u0) {
                        TextView textView = oqbVar.getTextView();
                        int i5 = xrb.G6;
                        vsb.X(textView, i5, null);
                        oqbVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            oqbVar.b(xd6.L0(2131751272), false);
                            break;
                        } else {
                            oqbVar.b(xd6.L0(2131751279), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = oqbVar.getTextView();
                    int i6 = xrb.p7;
                    vsb.X(textView2, i6, null);
                    oqbVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            oqbVar.b(xd6.L0(2131743371), false);
                            break;
                        }
                    } else {
                        oqbVar.b(xd6.L0(2131751262), false);
                        break;
                    }
                }
                break;
            case 3:
                oh5 oh5Var = (oh5) view;
                if (i != 2) {
                    if (i == zd2Var.v0) {
                        oh5Var.setText(xd6.L0(2131751264));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            oh5Var.setText(xd6.L0(2131743370));
                            break;
                        }
                    } else {
                        oh5Var.setText(xd6.L0(2131751246));
                        break;
                    }
                } else {
                    oh5Var.setText(xd6.L0(2131752962));
                    break;
                }
                break;
            case 4:
            case 9:
                final sob sobVar = (sob) view;
                boolean z5 = i3 != 2 || zd2Var.L;
                TLRPC.Chat chat = zd2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == zd2Var.A0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = zd2Var.P;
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
                    sobVar.d(xd6.M0(2131743337, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    sobVar.a(new Runnable(this) { // from class: xd2
                        public final /* synthetic */ yd2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            sob sobVar2 = sobVar;
                            yd2 yd2Var = this.b;
                            switch (b2) {
                                case 0:
                                    zd2 zd2Var2 = yd2Var.e;
                                    if (sobVar2.isEnabled()) {
                                        if (!zd2Var2.a0()) {
                                            boolean z7 = sobVar2.d.h;
                                            sobVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = zd2Var2.P;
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
                                            hl.W3(zd2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zd2Var2.getParentActivity());
                                            String M0 = xd6.M0(2131743366, null);
                                            id idVar = alertDialog$Builder.a;
                                            idVar.S = M0;
                                            idVar.U = xd6.M0(2131743364, null);
                                            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                            idVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (sobVar2.isEnabled()) {
                                        boolean z8 = sobVar2.d.h;
                                        sobVar2.setChecked(z8);
                                        zd2 zd2Var3 = yd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = zd2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        hl.W3(zd2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (sobVar2.isEnabled()) {
                                        boolean z10 = sobVar2.d.h;
                                        sobVar2.setChecked(z10);
                                        zd2 zd2Var4 = yd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = zd2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        hl.W3(zd2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dp1.n(i7, "/10"), !zd2Var.B0);
                    sobVar.setIcon(zd2Var.a0() ? R.drawable.permission_locked : 0);
                } else if (i == zd2Var.O0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    sobVar.d(xd6.M0(2131752346, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    sobVar.a(new Runnable(this) { // from class: xd2
                        public final /* synthetic */ yd2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            sob sobVar2 = sobVar;
                            yd2 yd2Var = this.b;
                            switch (b22) {
                                case 0:
                                    zd2 zd2Var2 = yd2Var.e;
                                    if (sobVar2.isEnabled()) {
                                        if (!zd2Var2.a0()) {
                                            boolean z7 = sobVar2.d.h;
                                            sobVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = zd2Var2.P;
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
                                            hl.W3(zd2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zd2Var2.getParentActivity());
                                            String M0 = xd6.M0(2131743366, null);
                                            id idVar = alertDialog$Builder.a;
                                            idVar.S = M0;
                                            idVar.U = xd6.M0(2131743364, null);
                                            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                            idVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (sobVar2.isEnabled()) {
                                        boolean z8 = sobVar2.d.h;
                                        sobVar2.setChecked(z8);
                                        zd2 zd2Var3 = yd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = zd2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        hl.W3(zd2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (sobVar2.isEnabled()) {
                                        boolean z10 = sobVar2.d.h;
                                        sobVar2.setChecked(z10);
                                        zd2 zd2Var4 = yd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = zd2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        hl.W3(zd2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dp1.n(i9, "/3"), !zd2Var.P0);
                } else if (i == zd2Var.T0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    sobVar.d(xd6.L0(2131752345), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    sobVar.a(new Runnable(this) { // from class: xd2
                        public final /* synthetic */ yd2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            sob sobVar2 = sobVar;
                            yd2 yd2Var = this.b;
                            switch (b22) {
                                case 0:
                                    zd2 zd2Var2 = yd2Var.e;
                                    if (sobVar2.isEnabled()) {
                                        if (!zd2Var2.a0()) {
                                            boolean z7 = sobVar2.d.h;
                                            sobVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = zd2Var2.P;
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
                                            hl.W3(zd2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(zd2Var2.getParentActivity());
                                            String M0 = xd6.M0(2131743366, null);
                                            id idVar = alertDialog$Builder.a;
                                            idVar.S = M0;
                                            idVar.U = xd6.M0(2131743364, null);
                                            alertDialog$Builder.j(xd6.M0(2131747550, null), null);
                                            idVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (sobVar2.isEnabled()) {
                                        boolean z8 = sobVar2.d.h;
                                        sobVar2.setChecked(z8);
                                        zd2 zd2Var3 = yd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = zd2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        hl.W3(zd2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (sobVar2.isEnabled()) {
                                        boolean z10 = sobVar2.d.h;
                                        sobVar2.setChecked(z10);
                                        zd2 zd2Var4 = yd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = zd2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        hl.W3(zd2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dp1.n(i11, "/3"), !zd2Var.U0);
                } else if (i == zd2Var.X) {
                    sobVar.c(xd6.L0(2131748442), zd2Var.L, true);
                    sobVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == zd2Var.Y) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            sobVar.c(xd6.L0(2131751924), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            sobVar.c(xd6.L0(2131751281), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            sobVar.c(xd6.L0(2131751280), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            sobVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == zd2Var.z0) {
                            sobVar.setEnabled((zd2Var.P.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        sobVar.c(xd6.L0(z3 ? 2131751924 : 2131743363), (zd2Var.P.change_info || tL_chatBannedRights.change_info) ? false : true, zd2Var.n0 != -1);
                        sobVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == zd2Var.Z) {
                    sobVar.c(xd6.L0(2131751269), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        sobVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.b0) {
                    if (jfc.v(user)) {
                        sobVar.c(xd6.L0(z4 ? 2131751284 : 2131751283), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        sobVar.c(xd6.L0(2131751247), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        sobVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.a0) {
                    sobVar.c(xd6.L0(2131751271), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        sobVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.c0) {
                    sobVar.c(xd6.L0(2131751276), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        sobVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.d0) {
                    if (z4) {
                        sobVar.c(xd6.L0(2131751278), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        sobVar.c(xd6.L0(2131751273), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        sobVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.e0) {
                    sobVar.c(xd6.L0(2131751288), z5 && tL_chatAdminRights2.add_admins, (zd2Var.g0 != -1 && z4) || zd2Var.f0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        sobVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.f0) {
                    sobVar.c(xd6.L0(2131751260), z5 && tL_chatAdminRights2.anonymous, zd2Var.n0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        sobVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.l0) {
                    String L0 = xd6.L0(2131751267);
                    TLRPC.ChatFull chatFull = zd2Var.y;
                    if (chatFull != null && user != null) {
                        if ((zd2Var.r ? zd2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            sobVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                sobVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    sobVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.g0) {
                    sobVar.c(xd6.L0(z3 ? 2131751925 : 2131751285), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        sobVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.o0) {
                    sobVar.c(xd6.L0(2131751923), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        sobVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.L0) {
                    sobVar.c(xd6.L0(2131744550), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        sobVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == zd2Var.n0) {
                    if (i3 == 0) {
                        sobVar.c(xd6.L0(2131748438), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        sobVar.c(xd6.L0(2131751657), (zd2Var.P.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        sobVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            sobVar.c(xd6.L0(2131748438), z5 && tL_chatAdminRights2.manage_topics, z2);
                            sobVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == zd2Var.h0) {
                    if (i3 == 0) {
                        if (gd2.P(3, chat)) {
                            sobVar.c(xd6.L0(2131751287), tL_chatAdminRights2.invite_users, true);
                        } else {
                            sobVar.c(xd6.L0(2131751286), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        sobVar.c(xd6.L0(2131743358), (zd2Var.P.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        sobVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            sobVar.c(xd6.L0(2131751286), z5 && tL_chatAdminRights2.invite_users, true);
                            sobVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == zd2Var.i0) {
                    if (i3 == 0 || i3 == 2) {
                        sobVar.c(xd6.L0(2131751270), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            sobVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        sobVar.c(xd6.L0(2131743339), (zd2Var.P.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        sobVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == zd2Var.j0) {
                    if (i3 == 0 || i3 == 2) {
                        sobVar.c(xd6.L0(2131751274), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            sobVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        sobVar.c(xd6.L0(2131743360), (zd2Var.P.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        sobVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == zd2Var.z0) {
                    sobVar.c(xd6.L0(2131743338), (zd2Var.P.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    sobVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                kga kgaVar = (kga) view;
                if (i3 != 2 || (i != zd2Var.p0 && i != zd2Var.x0)) {
                    kgaVar.setAlpha(1.0f);
                    break;
                } else {
                    kgaVar.setAlpha(zd2Var.K);
                    break;
                }
                break;
            case 6:
                zob zobVar = (zob) view;
                if (i == zd2Var.N0) {
                    int i12 = zd2Var.P.until_date;
                    zobVar.c(xd6.M0(2131743361, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? xd6.M0(2131743331, null) : xd6.v(zd2Var.P.until_date), false);
                    break;
                }
                break;
            case 7:
                kl8 kl8Var = (kl8) view;
                String M0 = (jfc.D(user) && zd2Var.x.creator) ? xd6.M0(2131752389, null) : xd6.M0(2131752487, null);
                this.d = true;
                kl8Var.getTextView().setEnabled(zd2Var.J || zd2Var.x.creator);
                kl8Var.getTextView().setSingleLine(true);
                kl8Var.getTextView().setImeOptions(6);
                kl8Var.o(zd2Var.T, M0, false);
                this.d = false;
                break;
            case 10:
                ch2 ch2Var = (ch2) view;
                boolean z7 = ch2Var.getTag() != null && ((Integer) ch2Var.getTag()).intValue() == i;
                ch2Var.setTag(Integer.valueOf(i));
                if (i != zd2Var.I0) {
                    if (i != zd2Var.K0) {
                        if (i != zd2Var.J0) {
                            if (i != zd2Var.C0) {
                                if (i != zd2Var.D0) {
                                    if (i != zd2Var.k0) {
                                        if (i != zd2Var.E0) {
                                            if (i != zd2Var.F0) {
                                                if (i != zd2Var.G0) {
                                                    if (i != zd2Var.H0) {
                                                        if (i != zd2Var.Q0) {
                                                            if (i != zd2Var.R0) {
                                                                if (i != zd2Var.S0) {
                                                                    if (i != zd2Var.V0) {
                                                                        if (i != zd2Var.W0) {
                                                                            if (i == zd2Var.X0) {
                                                                                ch2Var.e(xd6.M0(2131751277, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            ch2Var.e(xd6.M0(2131751275, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        ch2Var.e(xd6.M0(2131751268, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    ch2Var.e(xd6.M0(2131751278, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                ch2Var.e(xd6.M0(2131751276, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            ch2Var.e(xd6.M0(2131751269, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        ch2Var.e(xd6.M0(2131745326, null), "", (zd2Var.P.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        ch2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    ch2Var.e(xd6.M0(2131745323, null), "", (zd2Var.P.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    ch2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                ch2Var.e(xd6.M0(2131745329, null), "", (zd2Var.P.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                ch2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            ch2Var.e(xd6.M0(2131745328, null), "", (zd2Var.P.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            ch2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        ch2Var.e(xd6.M0(2131743334, null), "", (zd2Var.P.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        ch2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    ch2Var.e(xd6.M0(2131745324, null), "", (zd2Var.P.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    ch2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                ch2Var.e(xd6.M0(2131745327, null), "", (zd2Var.P.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                ch2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            ch2Var.e(xd6.M0(2131745322, null), "", (zd2Var.P.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            ch2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = xd6.M0(2131743359, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = zd2Var.P;
                        ch2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        ch2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    ch2Var.e(xd6.M0(2131745325, null), "", (zd2Var.P.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    ch2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((pnb) view).a(zd2Var.w, zd2Var.T, i3 == 0, false, new df2(this, (byte) 22));
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View secVar;
        View oh5Var;
        int i2;
        trb trbVar;
        Context context = this.c;
        zd2 zd2Var = this.e;
        switch (i) {
            case 0:
                secVar = new sec(context, null);
                vsb.h(xrb.d6, null, secVar);
                break;
            case 1:
                secVar = new fpb(context);
                break;
            case 2:
            default:
                secVar = new oqb(context);
                vsb.h(xrb.d6, null, secVar);
                break;
            case 3:
                oh5Var = new oh5(this.c, xrb.L6, 21, 15, true, null);
                vsb.h(xrb.d6, null, oh5Var);
                secVar = oh5Var;
                break;
            case 4:
            case 9:
                secVar = new sob(context);
                vsb.h(xrb.d6, null, secVar);
                break;
            case 5:
                secVar = new kga(context, (jl9) null);
                break;
            case 6:
                secVar = new zob(null, context, false);
                vsb.h(xrb.d6, null, secVar);
                break;
            case 7:
                kl8 kl8Var = new kl8(context, 0, null, null);
                vsb.h(xrb.d6, null, kl8Var);
                kl8Var.c(new b7(this, (byte) 12));
                secVar = kl8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                zd2Var.d = frameLayout;
                int i3 = xrb.a7;
                vsb.h(i3, null, frameLayout);
                zd2Var.e = new FrameLayout(context);
                in inVar = new in(context, true, false, false);
                zd2Var.f = inVar;
                inVar.setTypeface(hl.o());
                zd2Var.f.setTextColor(-1);
                zd2Var.f.setTextSize(hl.M(14.0f));
                zd2Var.f.setGravity(17);
                in inVar2 = zd2Var.f;
                StringBuilder sb = new StringBuilder(xd6.M0(2131754452, null));
                sb.append(" ");
                sb.append(xd6.M0(zd2Var.L ? 2131754451 : 2131754450, null));
                inVar2.setText(sb.toString());
                zd2Var.e.addView(zd2Var.f, rwe.e(-2, -2, 17));
                zd2Var.e.setBackground(prb.f(xrb.Fi, 4.0f));
                zd2Var.e.setOnClickListener(new t81(this, (byte) 14));
                zd2Var.d.addView(zd2Var.e, rwe.d(-1, 48.0f, lq7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                zd2Var.d.setLayoutParams(new gb9(-1, -2));
                View view = new View(context);
                vsb.h(i3, null, view);
                zd2Var.d.setClipChildren(false);
                zd2Var.d.setClipToPadding(false);
                zd2Var.d.addView(view, rwe.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                secVar = zd2Var.d;
                break;
            case 10:
                ch2 ch2Var = new ch2(this.c, 4, 21, false, zd2Var.getResourceProvider());
                ch2Var.setPad(1);
                ch2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ch2Var.getCheckBoxRound().b(xrb.V6, xrb.g7, xrb.k7);
                ch2Var.setEnabled(true);
                vsb.h(xrb.d6, null, ch2Var);
                secVar = ch2Var;
                break;
            case 11:
                i2 = ((e) zd2Var).currentAccount;
                long j = -zd2Var.s;
                trbVar = ((e) zd2Var).resourceProvider;
                oh5Var = new pnb(i2, j, trbVar, this.c);
                secVar = oh5Var;
                break;
        }
        return new ba9(secVar);
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        int b = ub9Var.b();
        zd2 zd2Var = this.e;
        if (b == zd2Var.v0) {
            zd2Var.q0(ub9Var.a);
        }
    }

    @Override // xa9
    public final void z(ub9 ub9Var) {
        int b = ub9Var.b();
        zd2 zd2Var = this.e;
        if (b != zd2Var.w0 || zd2Var.getParentActivity() == null) {
            return;
        }
        hl.u1(zd2Var.getParentActivity().getCurrentFocus());
    }
}
