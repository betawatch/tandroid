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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class wf2 extends ai9 {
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

    @Override // ai9
    public final boolean D(cj9 cj9Var) {
        TLRPC.Chat chat;
        int i = cj9Var.f;
        xf2 xf2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = xf2Var.Q;
        int i2 = xf2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = xf2Var.O;
        if (!xf2Var.x.creator || ((i2 != 0 && (i2 != 2 || !xf2Var.L)) || i != 4 || cj9Var.b() != xf2Var.f0)) {
            if (!xf2Var.J) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = cj9Var.b();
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

    @Override // gi9
    public final int b() {
        return this.e.W;
    }

    @Override // gi9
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

    @Override // gi9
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
    @Override // gi9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(cj9 cj9Var, int i) {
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
        int i4 = cj9Var.f;
        View view = cj9Var.a;
        switch (i4) {
            case 0:
                ((vnc) view).a(i3 == 2 ? wi6.L0(2131753143) : null, user);
                break;
            case 1:
                wxb wxbVar = (wxb) view;
                if (i != xf2Var.m0) {
                    if (i != xf2Var.s0) {
                        if (i == xf2Var.x0) {
                            wxbVar.setText(i3 == 0 ? wi6.Z(2131751262, (moc.D(user) && xf2Var.x.creator) ? wi6.L0(2131752388) : wi6.L0(2131752489)) : wi6.Z(2131751232, moc.r(user)));
                            break;
                        }
                    } else {
                        wxbVar.setText(wi6.L0(2131751281));
                        break;
                    }
                } else {
                    wxbVar.setText(wi6.L0(2131751265));
                    break;
                }
                break;
            case 2:
                fzb fzbVar = (fzb) view;
                if (i != xf2Var.q0) {
                    if (i == xf2Var.u0) {
                        TextView textView = fzbVar.getTextView();
                        int i5 = p0c.A6;
                        r1c.X(textView, i5, null);
                        fzbVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            fzbVar.b(wi6.L0(2131751271), false);
                            break;
                        } else {
                            fzbVar.b(wi6.L0(2131751278), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = fzbVar.getTextView();
                    int i6 = p0c.j7;
                    r1c.X(textView2, i6, null);
                    fzbVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            fzbVar.b(wi6.L0(2131743201), false);
                            break;
                        }
                    } else {
                        fzbVar.b(wi6.L0(2131751261), false);
                        break;
                    }
                }
                break;
            case 3:
                jm5 jm5Var = (jm5) view;
                if (i != 2) {
                    if (i == xf2Var.v0) {
                        jm5Var.setText(wi6.L0(2131751263));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            jm5Var.setText(wi6.L0(2131743200));
                            break;
                        }
                    } else {
                        jm5Var.setText(wi6.L0(2131751245));
                        break;
                    }
                } else {
                    jm5Var.setText(wi6.L0(2131752964));
                    break;
                }
                break;
            case 4:
            case 9:
                final jxb jxbVar = (jxb) view;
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
                    jxbVar.d(wi6.M0(2131743167, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    jxbVar.a(new Runnable(this) { // from class: vf2
                        public final /* synthetic */ wf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            jxb jxbVar2 = jxbVar;
                            wf2 wf2Var = this.b;
                            switch (b2) {
                                case 0:
                                    xf2 xf2Var2 = wf2Var.e;
                                    if (jxbVar2.isEnabled()) {
                                        if (!xf2Var2.b0()) {
                                            boolean z7 = jxbVar2.d.h;
                                            jxbVar2.setChecked(!z7);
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
                                            bm.Z3(xf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xf2Var2.getParentActivity());
                                            String M0 = wi6.M0(2131743196, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = wi6.M0(2131743194, null);
                                            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                            deVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (jxbVar2.isEnabled()) {
                                        boolean z8 = jxbVar2.d.h;
                                        jxbVar2.setChecked(z8);
                                        xf2 xf2Var3 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = xf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        bm.Z3(xf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (jxbVar2.isEnabled()) {
                                        boolean z10 = jxbVar2.d.h;
                                        jxbVar2.setChecked(z10);
                                        xf2 xf2Var4 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = xf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        bm.Z3(xf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, xr1.q(i7, "/10"), !xf2Var.B0);
                    jxbVar.setIcon(xf2Var.b0() ? R.drawable.permission_locked : 0);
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
                    jxbVar.d(wi6.M0(2131752345, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    jxbVar.a(new Runnable(this) { // from class: vf2
                        public final /* synthetic */ wf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            jxb jxbVar2 = jxbVar;
                            wf2 wf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    xf2 xf2Var2 = wf2Var.e;
                                    if (jxbVar2.isEnabled()) {
                                        if (!xf2Var2.b0()) {
                                            boolean z7 = jxbVar2.d.h;
                                            jxbVar2.setChecked(!z7);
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
                                            bm.Z3(xf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xf2Var2.getParentActivity());
                                            String M0 = wi6.M0(2131743196, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = wi6.M0(2131743194, null);
                                            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                            deVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (jxbVar2.isEnabled()) {
                                        boolean z8 = jxbVar2.d.h;
                                        jxbVar2.setChecked(z8);
                                        xf2 xf2Var3 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = xf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        bm.Z3(xf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (jxbVar2.isEnabled()) {
                                        boolean z10 = jxbVar2.d.h;
                                        jxbVar2.setChecked(z10);
                                        xf2 xf2Var4 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = xf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        bm.Z3(xf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, xr1.q(i9, "/3"), !xf2Var.P0);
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
                    jxbVar.d(wi6.L0(2131752344), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    jxbVar.a(new Runnable(this) { // from class: vf2
                        public final /* synthetic */ wf2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            jxb jxbVar2 = jxbVar;
                            wf2 wf2Var = this.b;
                            switch (b22) {
                                case 0:
                                    xf2 xf2Var2 = wf2Var.e;
                                    if (jxbVar2.isEnabled()) {
                                        if (!xf2Var2.b0()) {
                                            boolean z7 = jxbVar2.d.h;
                                            jxbVar2.setChecked(!z7);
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
                                            bm.Z3(xf2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xf2Var2.getParentActivity());
                                            String M0 = wi6.M0(2131743196, null);
                                            de deVar = alertDialog$Builder.a;
                                            deVar.S = M0;
                                            deVar.U = wi6.M0(2131743194, null);
                                            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
                                            deVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (jxbVar2.isEnabled()) {
                                        boolean z8 = jxbVar2.d.h;
                                        jxbVar2.setChecked(z8);
                                        xf2 xf2Var3 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = xf2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        bm.Z3(xf2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (jxbVar2.isEnabled()) {
                                        boolean z10 = jxbVar2.d.h;
                                        jxbVar2.setChecked(z10);
                                        xf2 xf2Var4 = wf2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = xf2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        bm.Z3(xf2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, xr1.q(i11, "/3"), !xf2Var.U0);
                } else if (i == xf2Var.X) {
                    jxbVar.c(wi6.L0(2131748365), xf2Var.L, true);
                    jxbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == xf2Var.Y) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            jxbVar.c(wi6.L0(2131751923), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            jxbVar.c(wi6.L0(2131751280), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            jxbVar.c(wi6.L0(2131751279), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            jxbVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == xf2Var.z0) {
                            jxbVar.setEnabled((xf2Var.P.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        jxbVar.c(wi6.L0(z3 ? 2131751923 : 2131743193), (xf2Var.P.change_info || tL_chatBannedRights.change_info) ? false : true, xf2Var.n0 != -1);
                        jxbVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == xf2Var.Z) {
                    jxbVar.c(wi6.L0(2131751268), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        jxbVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.b0) {
                    if (moc.v(user)) {
                        jxbVar.c(wi6.L0(z4 ? 2131751283 : 2131751282), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        jxbVar.c(wi6.L0(2131751246), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        jxbVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.a0) {
                    jxbVar.c(wi6.L0(2131751270), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        jxbVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.c0) {
                    jxbVar.c(wi6.L0(2131751275), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        jxbVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.d0) {
                    if (z4) {
                        jxbVar.c(wi6.L0(2131751277), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        jxbVar.c(wi6.L0(2131751272), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        jxbVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.e0) {
                    jxbVar.c(wi6.L0(2131751287), z5 && tL_chatAdminRights2.add_admins, (xf2Var.g0 != -1 && z4) || xf2Var.f0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        jxbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.f0) {
                    jxbVar.c(wi6.L0(2131751259), z5 && tL_chatAdminRights2.anonymous, xf2Var.n0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        jxbVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.l0) {
                    String L0 = wi6.L0(2131751266);
                    TLRPC.ChatFull chatFull = xf2Var.y;
                    if (chatFull != null && user != null) {
                        if ((xf2Var.r ? xf2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            jxbVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                jxbVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    jxbVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.g0) {
                    jxbVar.c(wi6.L0(z3 ? 2131751924 : 2131751284), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        jxbVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.o0) {
                    jxbVar.c(wi6.L0(2131751922), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        jxbVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.L0) {
                    jxbVar.c(wi6.L0(2131744382), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        jxbVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == xf2Var.n0) {
                    if (i3 == 0) {
                        jxbVar.c(wi6.L0(2131748361), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        jxbVar.c(wi6.L0(2131751656), (xf2Var.P.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        jxbVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            jxbVar.c(wi6.L0(2131748361), z5 && tL_chatAdminRights2.manage_topics, z2);
                            jxbVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == xf2Var.h0) {
                    if (i3 == 0) {
                        if (bf2.P(3, chat)) {
                            jxbVar.c(wi6.L0(2131751286), tL_chatAdminRights2.invite_users, true);
                        } else {
                            jxbVar.c(wi6.L0(2131751285), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        jxbVar.c(wi6.L0(2131743188), (xf2Var.P.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        jxbVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            jxbVar.c(wi6.L0(2131751285), z5 && tL_chatAdminRights2.invite_users, true);
                            jxbVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == xf2Var.i0) {
                    if (i3 == 0 || i3 == 2) {
                        jxbVar.c(wi6.L0(2131751269), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            jxbVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        jxbVar.c(wi6.L0(2131743169), (xf2Var.P.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        jxbVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == xf2Var.j0) {
                    if (i3 == 0 || i3 == 2) {
                        jxbVar.c(wi6.L0(2131751273), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            jxbVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        jxbVar.c(wi6.L0(2131743190), (xf2Var.P.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        jxbVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == xf2Var.z0) {
                    jxbVar.c(wi6.L0(2131743168), (xf2Var.P.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    jxbVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                aoa aoaVar = (aoa) view;
                if (i3 != 2 || (i != xf2Var.p0 && i != xf2Var.x0)) {
                    aoaVar.setAlpha(1.0f);
                    break;
                } else {
                    aoaVar.setAlpha(xf2Var.K);
                    break;
                }
                break;
            case 6:
                qxb qxbVar = (qxb) view;
                if (i == xf2Var.N0) {
                    int i12 = xf2Var.P.until_date;
                    qxbVar.c(wi6.M0(2131743191, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? wi6.M0(2131743161, null) : wi6.v(xf2Var.P.until_date), false);
                    break;
                }
                break;
            case 7:
                ms8 ms8Var = (ms8) view;
                String M0 = (moc.D(user) && xf2Var.x.creator) ? wi6.M0(2131752388, null) : wi6.M0(2131752489, null);
                this.d = true;
                ms8Var.getTextView().setEnabled(xf2Var.J || xf2Var.x.creator);
                ms8Var.getTextView().setSingleLine(true);
                ms8Var.getTextView().setImeOptions(6);
                ms8Var.o(xf2Var.T, M0, false);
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
                                                                                dj2Var.e(wi6.M0(2131751276, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            dj2Var.e(wi6.M0(2131751274, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        dj2Var.e(wi6.M0(2131751267, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    dj2Var.e(wi6.M0(2131751277, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                dj2Var.e(wi6.M0(2131751275, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            dj2Var.e(wi6.M0(2131751268, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        dj2Var.e(wi6.M0(2131745190, null), "", (xf2Var.P.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        dj2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    dj2Var.e(wi6.M0(2131745187, null), "", (xf2Var.P.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    dj2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                dj2Var.e(wi6.M0(2131745193, null), "", (xf2Var.P.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                dj2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            dj2Var.e(wi6.M0(2131745192, null), "", (xf2Var.P.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            dj2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        dj2Var.e(wi6.M0(2131743164, null), "", (xf2Var.P.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        dj2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    dj2Var.e(wi6.M0(2131745188, null), "", (xf2Var.P.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    dj2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                dj2Var.e(wi6.M0(2131745191, null), "", (xf2Var.P.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                dj2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            dj2Var.e(wi6.M0(2131745186, null), "", (xf2Var.P.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            dj2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = wi6.M0(2131743189, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = xf2Var.P;
                        dj2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        dj2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    dj2Var.e(wi6.M0(2131745189, null), "", (xf2Var.P.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    dj2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((gwb) view).a(xf2Var.w, xf2Var.T, i3 == 0, false, new ah2(this, (byte) 23));
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        View vncVar;
        View jm5Var;
        int i2;
        k0c k0cVar;
        Context context = this.c;
        xf2 xf2Var = this.e;
        switch (i) {
            case 0:
                vncVar = new vnc(context, null);
                r1c.h(p0c.X5, null, vncVar);
                break;
            case 1:
                vncVar = new wxb(context);
                break;
            case 2:
            default:
                vncVar = new fzb(context);
                r1c.h(p0c.X5, null, vncVar);
                break;
            case 3:
                jm5Var = new jm5(this.c, p0c.F6, 21, 15, true, null);
                r1c.h(p0c.X5, null, jm5Var);
                vncVar = jm5Var;
                break;
            case 4:
            case 9:
                vncVar = new jxb(context);
                r1c.h(p0c.X5, null, vncVar);
                break;
            case 5:
                vncVar = new aoa(context, (nu9) null);
                break;
            case 6:
                vncVar = new qxb(null, context, false);
                r1c.h(p0c.X5, null, vncVar);
                break;
            case 7:
                ms8 ms8Var = new ms8(context, 0, null, null);
                r1c.h(p0c.X5, null, ms8Var);
                ms8Var.c(new d7(this, (byte) 11));
                vncVar = ms8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                xf2Var.d = frameLayout;
                int i3 = p0c.U6;
                r1c.h(i3, null, frameLayout);
                xf2Var.e = new FrameLayout(context);
                jo joVar = new jo(context, true, false, false);
                xf2Var.f = joVar;
                joVar.setTypeface(bm.o());
                xf2Var.f.setTextColor(-1);
                xf2Var.f.setTextSize(bm.M(14.0f));
                xf2Var.f.setGravity(17);
                jo joVar2 = xf2Var.f;
                StringBuilder sb = new StringBuilder(wi6.M0(2131754452, null));
                sb.append(" ");
                sb.append(wi6.M0(xf2Var.L ? 2131754451 : 2131754450, null));
                joVar2.setText(sb.toString());
                xf2Var.e.addView(xf2Var.f, o6f.e(-2, -2, 17));
                xf2Var.e.setBackground(g0c.f(p0c.xi, 4.0f));
                xf2Var.e.setOnClickListener(new u81(this, (byte) 15));
                xf2Var.d.addView(xf2Var.e, o6f.d(-1, 48.0f, xw7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                xf2Var.d.setLayoutParams(new oi9(-1, -2));
                View view = new View(context);
                r1c.h(i3, null, view);
                xf2Var.d.setClipChildren(false);
                xf2Var.d.setClipToPadding(false);
                xf2Var.d.addView(view, o6f.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                vncVar = xf2Var.d;
                break;
            case 10:
                dj2 dj2Var = new dj2(4, 21, xf2Var.getResourceProvider(), this.c, false);
                dj2Var.setPad(1);
                dj2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                dj2Var.getCheckBoxRound().b(p0c.P6, p0c.a7, p0c.e7);
                dj2Var.setEnabled(true);
                r1c.h(p0c.X5, null, dj2Var);
                vncVar = dj2Var;
                break;
            case 11:
                i2 = ((e) xf2Var).currentAccount;
                long j = -xf2Var.s;
                k0cVar = ((e) xf2Var).resourceProvider;
                jm5Var = new gwb(i2, j, k0cVar, this.c);
                vncVar = jm5Var;
                break;
        }
        return new lh9(vncVar);
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        int b = cj9Var.b();
        xf2 xf2Var = this.e;
        if (b == xf2Var.v0) {
            xf2Var.s0(cj9Var.a);
        }
    }

    @Override // gi9
    public final void z(cj9 cj9Var) {
        int b = cj9Var.b();
        xf2 xf2Var = this.e;
        if (b != xf2Var.w0 || xf2Var.getParentActivity() == null) {
            return;
        }
        bm.x1(xf2Var.getParentActivity().getCurrentFocus());
    }
}
