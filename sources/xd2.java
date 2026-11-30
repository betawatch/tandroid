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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xd2 extends k99 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ yd2 e;

    public xd2(yd2 yd2Var, Context context) {
        this.e = yd2Var;
        if (yd2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        TLRPC.Chat chat;
        int i = na9Var.f;
        yd2 yd2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = yd2Var.Q;
        int i2 = yd2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = yd2Var.O;
        if (!yd2Var.x.creator || ((i2 != 0 && (i2 != 2 || !yd2Var.L)) || i != 4 || na9Var.b() != yd2Var.f0)) {
            if (!yd2Var.J) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = na9Var.b();
                if (b == yd2Var.X) {
                    if (!tL_chatAdminRights.add_admins && ((chat = yd2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !yd2Var.L) {
                        return false;
                    }
                    if (b == yd2Var.Y) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !yd2Var.F) {
                            return false;
                        }
                    } else {
                        if (b == yd2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == yd2Var.a0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == yd2Var.b0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == yd2Var.c0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == yd2Var.d0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == yd2Var.L0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == yd2Var.e0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == yd2Var.f0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == yd2Var.g0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == yd2Var.h0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == yd2Var.i0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == yd2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == yd2Var.n0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == yd2Var.V0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == yd2Var.W0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == yd2Var.X0) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == yd2Var.o0) {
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

    @Override // r99
    public final int b() {
        return this.e.W;
    }

    @Override // r99
    public final long c(int i) {
        yd2 yd2Var = this.e;
        if (yd2Var.E != 2) {
            return -1L;
        }
        if (i == yd2Var.X) {
            return 1L;
        }
        if (i == yd2Var.Y) {
            return 2L;
        }
        if (i == yd2Var.Z) {
            return 3L;
        }
        if (i == yd2Var.c0) {
            return 4L;
        }
        if (i == yd2Var.d0) {
            return 5L;
        }
        if (i == yd2Var.e0) {
            return 6L;
        }
        if (i == yd2Var.f0) {
            return 7L;
        }
        if (i == yd2Var.g0) {
            return 8L;
        }
        if (i == yd2Var.h0) {
            return 9L;
        }
        if (i == yd2Var.i0) {
            return 10L;
        }
        if (i == yd2Var.p0) {
            return 11L;
        }
        if (i == yd2Var.q0) {
            return 12L;
        }
        if (i == yd2Var.r0) {
            return 13L;
        }
        if (i == yd2Var.s0) {
            return 14L;
        }
        if (i == yd2Var.t0) {
            return 15L;
        }
        if (i == yd2Var.u0) {
            return 16L;
        }
        if (i == yd2Var.v0) {
            return 17L;
        }
        if (i == yd2Var.w0) {
            return 18L;
        }
        if (i == yd2Var.x0) {
            return 19L;
        }
        if (i == yd2Var.z0) {
            return 20L;
        }
        if (i == yd2Var.C0) {
            return 21L;
        }
        if (i == yd2Var.I0) {
            return 22L;
        }
        if (i == yd2Var.J0) {
            return 23L;
        }
        if (i == yd2Var.K0) {
            return 24L;
        }
        if (i == yd2Var.L0) {
            return 25L;
        }
        if (i == yd2Var.M0) {
            return 26L;
        }
        if (i == yd2Var.N0) {
            return 27L;
        }
        if (i == yd2Var.y0) {
            return 28L;
        }
        if (i == yd2Var.n0) {
            return 29L;
        }
        if (i == yd2Var.D0) {
            return 30L;
        }
        if (i == yd2Var.F0) {
            return 31L;
        }
        if (i == yd2Var.E0) {
            return 32L;
        }
        if (i == yd2Var.G0) {
            return 33L;
        }
        if (i == yd2Var.H0) {
            return 34L;
        }
        if (i == yd2Var.A0) {
            return 35L;
        }
        if (i == yd2Var.O0) {
            return 36L;
        }
        if (i == yd2Var.Q0) {
            return 37L;
        }
        if (i == yd2Var.R0) {
            return 38L;
        }
        if (i == yd2Var.S0) {
            return 39L;
        }
        if (i == yd2Var.T0) {
            return 40L;
        }
        if (i == yd2Var.V0) {
            return 41L;
        }
        if (i == yd2Var.W0) {
            return 42L;
        }
        if (i == yd2Var.X0) {
            return 43L;
        }
        if (i == yd2Var.a0) {
            return 44L;
        }
        if (i == yd2Var.j0) {
            return 45L;
        }
        if (i == yd2Var.k0) {
            return 46L;
        }
        if (i == yd2Var.l0) {
            return 47L;
        }
        if (i == yd2Var.m0) {
            return 48L;
        }
        if (i == yd2Var.o0) {
            return 49L;
        }
        return i == yd2Var.b0 ? 50L : 0L;
    }

    @Override // r99
    public final int d(int i) {
        yd2 yd2Var = this.e;
        if (i == yd2Var.I0 || i == yd2Var.K0 || i == yd2Var.J0 || i == yd2Var.C0 || i == yd2Var.D0 || i == yd2Var.F0 || i == yd2Var.E0 || i == yd2Var.H0 || i == yd2Var.G0 || i == yd2Var.k0 || i == yd2Var.Q0 || i == yd2Var.R0 || i == yd2Var.S0 || i == yd2Var.V0 || i == yd2Var.W0 || i == yd2Var.X0) {
            return 10;
        }
        if (i == yd2Var.A0 || i == yd2Var.O0 || i == yd2Var.T0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == yd2Var.p0 || i == yd2Var.r0 || i == yd2Var.M0 || i == yd2Var.t0) {
            return 5;
        }
        if (i == 2 || i == yd2Var.v0) {
            return 3;
        }
        if (i == yd2Var.Y || i == yd2Var.Z || i == yd2Var.a0 || i == yd2Var.c0 || i == yd2Var.d0 || i == yd2Var.e0 || i == yd2Var.g0 || i == yd2Var.h0 || i == yd2Var.i0 || i == yd2Var.j0 || i == yd2Var.z0 || i == yd2Var.f0 || i == yd2Var.L0 || i == yd2Var.X || i == yd2Var.n0 || i == yd2Var.l0 || i == yd2Var.o0 || i == yd2Var.b0) {
            return 4;
        }
        if (i == yd2Var.s0 || i == yd2Var.x0 || i == yd2Var.m0) {
            return 1;
        }
        if (i == yd2Var.N0) {
            return 6;
        }
        if (i == yd2Var.w0) {
            return 11;
        }
        return i == yd2Var.y0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        int i2;
        boolean z;
        yd2 yd2Var = this.e;
        boolean z2 = yd2Var.V;
        boolean z3 = yd2Var.G;
        boolean z4 = yd2Var.F;
        TLRPC.User user = yd2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = yd2Var.O;
        int i3 = yd2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = yd2Var.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = yd2Var.Q;
        int i4 = na9Var.f;
        View view = na9Var.a;
        switch (i4) {
            case 0:
                ((ldc) view).a(i3 == 2 ? sc6.L0(2131753141) : null, user);
                break;
            case 1:
                xnb xnbVar = (xnb) view;
                if (i != yd2Var.m0) {
                    if (i != yd2Var.s0) {
                        if (i == yd2Var.x0) {
                            xnbVar.setText(i3 == 0 ? sc6.Z(2131751263, (cec.D(user) && yd2Var.x.creator) ? sc6.L0(2131752389) : sc6.L0(2131752487)) : sc6.Z(2131751233, cec.r(user)));
                            break;
                        }
                    } else {
                        xnbVar.setText(sc6.L0(2131751282));
                        break;
                    }
                } else {
                    xnbVar.setText(sc6.L0(2131751266));
                    break;
                }
                break;
            case 2:
                gpb gpbVar = (gpb) view;
                if (i != yd2Var.q0) {
                    if (i == yd2Var.u0) {
                        TextView textView = gpbVar.getTextView();
                        int i5 = pqb.G6;
                        nrb.X(textView, i5, null);
                        gpbVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            gpbVar.b(sc6.L0(2131751272), false);
                            break;
                        } else {
                            gpbVar.b(sc6.L0(2131751279), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = gpbVar.getTextView();
                    int i6 = pqb.p7;
                    nrb.X(textView2, i6, null);
                    gpbVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            gpbVar.b(sc6.L0(2131743371), false);
                            break;
                        }
                    } else {
                        gpbVar.b(sc6.L0(2131751262), false);
                        break;
                    }
                }
                break;
            case 3:
                kg5 kg5Var = (kg5) view;
                if (i != 2) {
                    if (i == yd2Var.v0) {
                        kg5Var.setText(sc6.L0(2131751264));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            kg5Var.setText(sc6.L0(2131743370));
                            break;
                        }
                    } else {
                        kg5Var.setText(sc6.L0(2131751246));
                        break;
                    }
                } else {
                    kg5Var.setText(sc6.L0(2131752962));
                    break;
                }
                break;
            case 4:
            case 9:
                final knb knbVar = (knb) view;
                boolean z5 = i3 != 2 || yd2Var.L;
                TLRPC.Chat chat = yd2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == yd2Var.A0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = yd2Var.P;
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
                    knbVar.d(sc6.M0(2131743337, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    knbVar.a(new Runnable(this) { // from class: wd2
                        public final /* synthetic */ xd2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            knb knbVar2 = knbVar;
                            xd2 xd2Var = this.b;
                            switch (b2) {
                                case 0:
                                    yd2 yd2Var2 = xd2Var.e;
                                    if (knbVar2.isEnabled()) {
                                        if (!yd2Var2.Z()) {
                                            boolean z7 = knbVar2.d.h;
                                            knbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = yd2Var2.P;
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
                                            gl.W3(yd2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yd2Var2.getParentActivity());
                                            String M0 = sc6.M0(2131743366, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M0;
                                            hdVar.U = sc6.M0(2131743364, null);
                                            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                            hdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (knbVar2.isEnabled()) {
                                        boolean z8 = knbVar2.d.h;
                                        knbVar2.setChecked(z8);
                                        yd2 yd2Var3 = xd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = yd2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        gl.W3(yd2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (knbVar2.isEnabled()) {
                                        boolean z10 = knbVar2.d.h;
                                        knbVar2.setChecked(z10);
                                        yd2 yd2Var4 = xd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = yd2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        gl.W3(yd2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dp1.n(i7, "/10"), !yd2Var.B0);
                    knbVar.setIcon(yd2Var.Z() ? R.drawable.permission_locked : 0);
                } else if (i == yd2Var.O0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    knbVar.d(sc6.M0(2131752346, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    knbVar.a(new Runnable(this) { // from class: wd2
                        public final /* synthetic */ xd2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            knb knbVar2 = knbVar;
                            xd2 xd2Var = this.b;
                            switch (b22) {
                                case 0:
                                    yd2 yd2Var2 = xd2Var.e;
                                    if (knbVar2.isEnabled()) {
                                        if (!yd2Var2.Z()) {
                                            boolean z7 = knbVar2.d.h;
                                            knbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = yd2Var2.P;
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
                                            gl.W3(yd2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yd2Var2.getParentActivity());
                                            String M0 = sc6.M0(2131743366, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M0;
                                            hdVar.U = sc6.M0(2131743364, null);
                                            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                            hdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (knbVar2.isEnabled()) {
                                        boolean z8 = knbVar2.d.h;
                                        knbVar2.setChecked(z8);
                                        yd2 yd2Var3 = xd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = yd2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        gl.W3(yd2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (knbVar2.isEnabled()) {
                                        boolean z10 = knbVar2.d.h;
                                        knbVar2.setChecked(z10);
                                        yd2 yd2Var4 = xd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = yd2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        gl.W3(yd2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dp1.n(i9, "/3"), !yd2Var.P0);
                } else if (i == yd2Var.T0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    knbVar.d(sc6.L0(2131752345), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    knbVar.a(new Runnable(this) { // from class: wd2
                        public final /* synthetic */ xd2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            knb knbVar2 = knbVar;
                            xd2 xd2Var = this.b;
                            switch (b22) {
                                case 0:
                                    yd2 yd2Var2 = xd2Var.e;
                                    if (knbVar2.isEnabled()) {
                                        if (!yd2Var2.Z()) {
                                            boolean z7 = knbVar2.d.h;
                                            knbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = yd2Var2.P;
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
                                            gl.W3(yd2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(yd2Var2.getParentActivity());
                                            String M0 = sc6.M0(2131743366, null);
                                            hd hdVar = alertDialog$Builder.a;
                                            hdVar.S = M0;
                                            hdVar.U = sc6.M0(2131743364, null);
                                            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                                            hdVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (knbVar2.isEnabled()) {
                                        boolean z8 = knbVar2.d.h;
                                        knbVar2.setChecked(z8);
                                        yd2 yd2Var3 = xd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = yd2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        gl.W3(yd2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (knbVar2.isEnabled()) {
                                        boolean z10 = knbVar2.d.h;
                                        knbVar2.setChecked(z10);
                                        yd2 yd2Var4 = xd2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = yd2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        gl.W3(yd2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, dp1.n(i11, "/3"), !yd2Var.U0);
                } else if (i == yd2Var.X) {
                    knbVar.c(sc6.L0(2131748442), yd2Var.L, true);
                    knbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == yd2Var.Y) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            knbVar.c(sc6.L0(2131751924), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            knbVar.c(sc6.L0(2131751281), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            knbVar.c(sc6.L0(2131751280), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            knbVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == yd2Var.z0) {
                            knbVar.setEnabled((yd2Var.P.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        knbVar.c(sc6.L0(z3 ? 2131751924 : 2131743363), (yd2Var.P.change_info || tL_chatBannedRights.change_info) ? false : true, yd2Var.n0 != -1);
                        knbVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == yd2Var.Z) {
                    knbVar.c(sc6.L0(2131751269), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        knbVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.b0) {
                    if (cec.v(user)) {
                        knbVar.c(sc6.L0(z4 ? 2131751284 : 2131751283), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        knbVar.c(sc6.L0(2131751247), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        knbVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.a0) {
                    knbVar.c(sc6.L0(2131751271), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        knbVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.c0) {
                    knbVar.c(sc6.L0(2131751276), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        knbVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.d0) {
                    if (z4) {
                        knbVar.c(sc6.L0(2131751278), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        knbVar.c(sc6.L0(2131751273), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        knbVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.e0) {
                    knbVar.c(sc6.L0(2131751288), z5 && tL_chatAdminRights2.add_admins, (yd2Var.g0 != -1 && z4) || yd2Var.f0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        knbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.f0) {
                    knbVar.c(sc6.L0(2131751260), z5 && tL_chatAdminRights2.anonymous, yd2Var.n0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        knbVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.l0) {
                    String L0 = sc6.L0(2131751267);
                    TLRPC.ChatFull chatFull = yd2Var.y;
                    if (chatFull != null && user != null) {
                        if ((yd2Var.r ? yd2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            knbVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                knbVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    knbVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.g0) {
                    knbVar.c(sc6.L0(z3 ? 2131751925 : 2131751285), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        knbVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.o0) {
                    knbVar.c(sc6.L0(2131751923), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        knbVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.L0) {
                    knbVar.c(sc6.L0(2131744550), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        knbVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == yd2Var.n0) {
                    if (i3 == 0) {
                        knbVar.c(sc6.L0(2131748438), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        knbVar.c(sc6.L0(2131751657), (yd2Var.P.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        knbVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            knbVar.c(sc6.L0(2131748438), z5 && tL_chatAdminRights2.manage_topics, z2);
                            knbVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == yd2Var.h0) {
                    if (i3 == 0) {
                        if (fd2.P(3, chat)) {
                            knbVar.c(sc6.L0(2131751287), tL_chatAdminRights2.invite_users, true);
                        } else {
                            knbVar.c(sc6.L0(2131751286), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        knbVar.c(sc6.L0(2131743358), (yd2Var.P.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        knbVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            knbVar.c(sc6.L0(2131751286), z5 && tL_chatAdminRights2.invite_users, true);
                            knbVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == yd2Var.i0) {
                    if (i3 == 0 || i3 == 2) {
                        knbVar.c(sc6.L0(2131751270), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            knbVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        knbVar.c(sc6.L0(2131743339), (yd2Var.P.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        knbVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == yd2Var.j0) {
                    if (i3 == 0 || i3 == 2) {
                        knbVar.c(sc6.L0(2131751274), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            knbVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        knbVar.c(sc6.L0(2131743360), (yd2Var.P.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        knbVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == yd2Var.z0) {
                    knbVar.c(sc6.L0(2131743338), (yd2Var.P.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    knbVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                efa efaVar = (efa) view;
                if (i3 != 2 || (i != yd2Var.p0 && i != yd2Var.x0)) {
                    efaVar.setAlpha(1.0f);
                    break;
                } else {
                    efaVar.setAlpha(yd2Var.K);
                    break;
                }
                break;
            case 6:
                rnb rnbVar = (rnb) view;
                if (i == yd2Var.N0) {
                    int i12 = yd2Var.P.until_date;
                    rnbVar.c(sc6.M0(2131743361, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? sc6.M0(2131743331, null) : sc6.v(yd2Var.P.until_date), false);
                    break;
                }
                break;
            case 7:
                bk8 bk8Var = (bk8) view;
                String M0 = (cec.D(user) && yd2Var.x.creator) ? sc6.M0(2131752389, null) : sc6.M0(2131752487, null);
                this.d = true;
                bk8Var.getTextView().setEnabled(yd2Var.J || yd2Var.x.creator);
                bk8Var.getTextView().setSingleLine(true);
                bk8Var.getTextView().setImeOptions(6);
                bk8Var.o(yd2Var.T, M0, false);
                this.d = false;
                break;
            case 10:
                bh2 bh2Var = (bh2) view;
                boolean z7 = bh2Var.getTag() != null && ((Integer) bh2Var.getTag()).intValue() == i;
                bh2Var.setTag(Integer.valueOf(i));
                if (i != yd2Var.I0) {
                    if (i != yd2Var.K0) {
                        if (i != yd2Var.J0) {
                            if (i != yd2Var.C0) {
                                if (i != yd2Var.D0) {
                                    if (i != yd2Var.k0) {
                                        if (i != yd2Var.E0) {
                                            if (i != yd2Var.F0) {
                                                if (i != yd2Var.G0) {
                                                    if (i != yd2Var.H0) {
                                                        if (i != yd2Var.Q0) {
                                                            if (i != yd2Var.R0) {
                                                                if (i != yd2Var.S0) {
                                                                    if (i != yd2Var.V0) {
                                                                        if (i != yd2Var.W0) {
                                                                            if (i == yd2Var.X0) {
                                                                                bh2Var.e(sc6.M0(2131751277, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            bh2Var.e(sc6.M0(2131751275, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        bh2Var.e(sc6.M0(2131751268, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    bh2Var.e(sc6.M0(2131751278, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                bh2Var.e(sc6.M0(2131751276, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            bh2Var.e(sc6.M0(2131751269, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        bh2Var.e(sc6.M0(2131745326, null), "", (yd2Var.P.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        bh2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    bh2Var.e(sc6.M0(2131745323, null), "", (yd2Var.P.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    bh2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                bh2Var.e(sc6.M0(2131745329, null), "", (yd2Var.P.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                bh2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            bh2Var.e(sc6.M0(2131745328, null), "", (yd2Var.P.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            bh2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        bh2Var.e(sc6.M0(2131743334, null), "", (yd2Var.P.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        bh2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    bh2Var.e(sc6.M0(2131745324, null), "", (yd2Var.P.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    bh2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                bh2Var.e(sc6.M0(2131745327, null), "", (yd2Var.P.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                bh2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            bh2Var.e(sc6.M0(2131745322, null), "", (yd2Var.P.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            bh2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = sc6.M0(2131743359, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = yd2Var.P;
                        bh2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        bh2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    bh2Var.e(sc6.M0(2131745325, null), "", (yd2Var.P.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    bh2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((hmb) view).a(yd2Var.w, yd2Var.T, i3 == 0, false, new cf2(this, (byte) 22));
                break;
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View ldcVar;
        View kg5Var;
        int i2;
        kqb kqbVar;
        Context context = this.c;
        yd2 yd2Var = this.e;
        switch (i) {
            case 0:
                ldcVar = new ldc(context, null);
                nrb.h(pqb.d6, null, ldcVar);
                break;
            case 1:
                ldcVar = new xnb(context);
                break;
            case 2:
            default:
                ldcVar = new gpb(context);
                nrb.h(pqb.d6, null, ldcVar);
                break;
            case 3:
                kg5Var = new kg5(this.c, pqb.L6, 21, 15, true, null);
                nrb.h(pqb.d6, null, kg5Var);
                ldcVar = kg5Var;
                break;
            case 4:
            case 9:
                ldcVar = new knb(context);
                nrb.h(pqb.d6, null, ldcVar);
                break;
            case 5:
                ldcVar = new efa(context, (ck9) null);
                break;
            case 6:
                ldcVar = new rnb(null, context, false);
                nrb.h(pqb.d6, null, ldcVar);
                break;
            case 7:
                bk8 bk8Var = new bk8(context, 0, null, null);
                nrb.h(pqb.d6, null, bk8Var);
                bk8Var.c(new b7(this, (byte) 12));
                ldcVar = bk8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                yd2Var.d = frameLayout;
                int i3 = pqb.a7;
                nrb.h(i3, null, frameLayout);
                yd2Var.e = new FrameLayout(context);
                hn hnVar = new hn(context, true, false, false);
                yd2Var.f = hnVar;
                hnVar.setTypeface(gl.o());
                yd2Var.f.setTextColor(-1);
                yd2Var.f.setTextSize(gl.M(14.0f));
                yd2Var.f.setGravity(17);
                hn hnVar2 = yd2Var.f;
                StringBuilder sb = new StringBuilder(sc6.M0(2131754452, null));
                sb.append(" ");
                sb.append(sc6.M0(yd2Var.L ? 2131754451 : 2131754450, null));
                hnVar2.setText(sb.toString());
                yd2Var.e.addView(yd2Var.f, que.e(-2, -2, 17));
                yd2Var.e.setBackground(gqb.f(pqb.Fi, 4.0f));
                yd2Var.e.setOnClickListener(new t81(this, (byte) 14));
                yd2Var.d.addView(yd2Var.e, que.d(-1, 48.0f, ep7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                yd2Var.d.setLayoutParams(new z99(-1, -2));
                View view = new View(context);
                nrb.h(i3, null, view);
                yd2Var.d.setClipChildren(false);
                yd2Var.d.setClipToPadding(false);
                yd2Var.d.addView(view, que.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                ldcVar = yd2Var.d;
                break;
            case 10:
                bh2 bh2Var = new bh2(this.c, 4, 21, false, yd2Var.getResourceProvider());
                bh2Var.setPad(1);
                bh2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                bh2Var.getCheckBoxRound().b(pqb.V6, pqb.g7, pqb.k7);
                bh2Var.setEnabled(true);
                nrb.h(pqb.d6, null, bh2Var);
                ldcVar = bh2Var;
                break;
            case 11:
                i2 = ((e) yd2Var).currentAccount;
                long j = -yd2Var.s;
                kqbVar = ((e) yd2Var).resourceProvider;
                kg5Var = new hmb(i2, j, kqbVar, this.c);
                ldcVar = kg5Var;
                break;
        }
        return new v89(ldcVar);
    }

    @Override // r99
    public final void y(na9 na9Var) {
        int b = na9Var.b();
        yd2 yd2Var = this.e;
        if (b == yd2Var.v0) {
            yd2Var.p0(na9Var.a);
        }
    }

    @Override // r99
    public final void z(na9 na9Var) {
        int b = na9Var.b();
        yd2 yd2Var = this.e;
        if (b != yd2Var.w0 || yd2Var.getParentActivity() == null) {
            return;
        }
        gl.u1(yd2Var.getParentActivity().getCurrentFocus());
    }
}
