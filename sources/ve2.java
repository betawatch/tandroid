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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ve2 extends t99 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ we2 e;

    public ve2(we2 we2Var, Context context) {
        this.e = we2Var;
        if (we2Var.E == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // t99
    public final boolean D(xa9 xa9Var) {
        TLRPC.Chat chat;
        int i = xa9Var.f;
        we2 we2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = we2Var.Q;
        int i2 = we2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = we2Var.O;
        if (!we2Var.x.creator || ((i2 != 0 && (i2 != 2 || !we2Var.L)) || i != 4 || xa9Var.b() != we2Var.f0)) {
            if (!we2Var.J) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = xa9Var.b();
                if (b == we2Var.X) {
                    if (!tL_chatAdminRights.add_admins && ((chat = we2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !we2Var.L) {
                        return false;
                    }
                    if (b == we2Var.Y) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !we2Var.F) {
                            return false;
                        }
                    } else {
                        if (b == we2Var.Z) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == we2Var.a0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == we2Var.b0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == we2Var.c0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == we2Var.d0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == we2Var.L0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == we2Var.e0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == we2Var.f0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == we2Var.g0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == we2Var.h0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == we2Var.i0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == we2Var.j0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == we2Var.n0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == we2Var.V0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == we2Var.W0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == we2Var.X0) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == we2Var.o0) {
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

    @Override // aa9
    public final int b() {
        return this.e.W;
    }

    @Override // aa9
    public final long c(int i) {
        we2 we2Var = this.e;
        if (we2Var.E != 2) {
            return -1L;
        }
        if (i == we2Var.X) {
            return 1L;
        }
        if (i == we2Var.Y) {
            return 2L;
        }
        if (i == we2Var.Z) {
            return 3L;
        }
        if (i == we2Var.c0) {
            return 4L;
        }
        if (i == we2Var.d0) {
            return 5L;
        }
        if (i == we2Var.e0) {
            return 6L;
        }
        if (i == we2Var.f0) {
            return 7L;
        }
        if (i == we2Var.g0) {
            return 8L;
        }
        if (i == we2Var.h0) {
            return 9L;
        }
        if (i == we2Var.i0) {
            return 10L;
        }
        if (i == we2Var.p0) {
            return 11L;
        }
        if (i == we2Var.q0) {
            return 12L;
        }
        if (i == we2Var.r0) {
            return 13L;
        }
        if (i == we2Var.s0) {
            return 14L;
        }
        if (i == we2Var.t0) {
            return 15L;
        }
        if (i == we2Var.u0) {
            return 16L;
        }
        if (i == we2Var.v0) {
            return 17L;
        }
        if (i == we2Var.w0) {
            return 18L;
        }
        if (i == we2Var.x0) {
            return 19L;
        }
        if (i == we2Var.z0) {
            return 20L;
        }
        if (i == we2Var.C0) {
            return 21L;
        }
        if (i == we2Var.I0) {
            return 22L;
        }
        if (i == we2Var.J0) {
            return 23L;
        }
        if (i == we2Var.K0) {
            return 24L;
        }
        if (i == we2Var.L0) {
            return 25L;
        }
        if (i == we2Var.M0) {
            return 26L;
        }
        if (i == we2Var.N0) {
            return 27L;
        }
        if (i == we2Var.y0) {
            return 28L;
        }
        if (i == we2Var.n0) {
            return 29L;
        }
        if (i == we2Var.D0) {
            return 30L;
        }
        if (i == we2Var.F0) {
            return 31L;
        }
        if (i == we2Var.E0) {
            return 32L;
        }
        if (i == we2Var.G0) {
            return 33L;
        }
        if (i == we2Var.H0) {
            return 34L;
        }
        if (i == we2Var.A0) {
            return 35L;
        }
        if (i == we2Var.O0) {
            return 36L;
        }
        if (i == we2Var.Q0) {
            return 37L;
        }
        if (i == we2Var.R0) {
            return 38L;
        }
        if (i == we2Var.S0) {
            return 39L;
        }
        if (i == we2Var.T0) {
            return 40L;
        }
        if (i == we2Var.V0) {
            return 41L;
        }
        if (i == we2Var.W0) {
            return 42L;
        }
        if (i == we2Var.X0) {
            return 43L;
        }
        if (i == we2Var.a0) {
            return 44L;
        }
        if (i == we2Var.j0) {
            return 45L;
        }
        if (i == we2Var.k0) {
            return 46L;
        }
        if (i == we2Var.l0) {
            return 47L;
        }
        if (i == we2Var.m0) {
            return 48L;
        }
        if (i == we2Var.o0) {
            return 49L;
        }
        return i == we2Var.b0 ? 50L : 0L;
    }

    @Override // aa9
    public final int d(int i) {
        we2 we2Var = this.e;
        if (i == we2Var.I0 || i == we2Var.K0 || i == we2Var.J0 || i == we2Var.C0 || i == we2Var.D0 || i == we2Var.F0 || i == we2Var.E0 || i == we2Var.H0 || i == we2Var.G0 || i == we2Var.k0 || i == we2Var.Q0 || i == we2Var.R0 || i == we2Var.S0 || i == we2Var.V0 || i == we2Var.W0 || i == we2Var.X0) {
            return 10;
        }
        if (i == we2Var.A0 || i == we2Var.O0 || i == we2Var.T0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == we2Var.p0 || i == we2Var.r0 || i == we2Var.M0 || i == we2Var.t0) {
            return 5;
        }
        if (i == 2 || i == we2Var.v0) {
            return 3;
        }
        if (i == we2Var.Y || i == we2Var.Z || i == we2Var.a0 || i == we2Var.c0 || i == we2Var.d0 || i == we2Var.e0 || i == we2Var.g0 || i == we2Var.h0 || i == we2Var.i0 || i == we2Var.j0 || i == we2Var.z0 || i == we2Var.f0 || i == we2Var.L0 || i == we2Var.X || i == we2Var.n0 || i == we2Var.l0 || i == we2Var.o0 || i == we2Var.b0) {
            return 4;
        }
        if (i == we2Var.s0 || i == we2Var.x0 || i == we2Var.m0) {
            return 1;
        }
        if (i == we2Var.N0) {
            return 6;
        }
        if (i == we2Var.w0) {
            return 11;
        }
        return i == we2Var.y0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // aa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(xa9 xa9Var, int i) {
        int i2;
        boolean z;
        we2 we2Var = this.e;
        boolean z2 = we2Var.V;
        boolean z3 = we2Var.G;
        boolean z4 = we2Var.F;
        TLRPC.User user = we2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = we2Var.O;
        int i3 = we2Var.E;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = we2Var.N;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = we2Var.Q;
        int i4 = xa9Var.f;
        View view = xa9Var.a;
        switch (i4) {
            case 0:
                ((wdc) view).a(i3 == 2 ? nd6.L0(2131753117) : null, user);
                break;
            case 1:
                job jobVar = (job) view;
                if (i != we2Var.m0) {
                    if (i != we2Var.s0) {
                        if (i == we2Var.x0) {
                            jobVar.setText(i3 == 0 ? nd6.Z(2131751239, (nec.D(user) && we2Var.x.creator) ? nd6.L0(2131752365) : nd6.L0(2131752463)) : nd6.Z(2131751209, nec.r(user)));
                            break;
                        }
                    } else {
                        jobVar.setText(nd6.L0(2131751258));
                        break;
                    }
                } else {
                    jobVar.setText(nd6.L0(2131751242));
                    break;
                }
                break;
            case 2:
                rpb rpbVar = (rpb) view;
                if (i != we2Var.q0) {
                    if (i == we2Var.u0) {
                        TextView textView = rpbVar.getTextView();
                        int i5 = brb.G6;
                        asb.X(textView, i5, null);
                        rpbVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            rpbVar.b(nd6.L0(2131751248), false);
                            break;
                        } else {
                            rpbVar.b(nd6.L0(2131751255), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = rpbVar.getTextView();
                    int i6 = brb.p7;
                    asb.X(textView2, i6, null);
                    rpbVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            rpbVar.b(nd6.L0(2131743347), false);
                            break;
                        }
                    } else {
                        rpbVar.b(nd6.L0(2131751238), false);
                        break;
                    }
                }
                break;
            case 3:
                fh5 fh5Var = (fh5) view;
                if (i != 2) {
                    if (i == we2Var.v0) {
                        fh5Var.setText(nd6.L0(2131751240));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            fh5Var.setText(nd6.L0(2131743346));
                            break;
                        }
                    } else {
                        fh5Var.setText(nd6.L0(2131751222));
                        break;
                    }
                } else {
                    fh5Var.setText(nd6.L0(2131752938));
                    break;
                }
                break;
            case 4:
            case 9:
                final wnb wnbVar = (wnb) view;
                boolean z5 = i3 != 2 || we2Var.L;
                TLRPC.Chat chat = we2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == we2Var.A0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = we2Var.P;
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
                    wnbVar.d(nd6.M0(2131743313, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    wnbVar.a(new Runnable(this) { // from class: ue2
                        public final /* synthetic */ ve2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            wnb wnbVar2 = wnbVar;
                            ve2 ve2Var = this.b;
                            switch (b2) {
                                case 0:
                                    we2 we2Var2 = ve2Var.e;
                                    if (wnbVar2.isEnabled()) {
                                        if (!we2Var2.b0()) {
                                            boolean z7 = wnbVar2.d.h;
                                            wnbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = we2Var2.P;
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
                                            hm.V3(we2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(we2Var2.getParentActivity());
                                            String M0 = nd6.M0(2131743342, null);
                                            ie ieVar = alertDialog$Builder.a;
                                            ieVar.S = M0;
                                            ieVar.U = nd6.M0(2131743340, null);
                                            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                            ieVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (wnbVar2.isEnabled()) {
                                        boolean z8 = wnbVar2.d.h;
                                        wnbVar2.setChecked(z8);
                                        we2 we2Var3 = ve2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = we2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        hm.V3(we2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (wnbVar2.isEnabled()) {
                                        boolean z10 = wnbVar2.d.h;
                                        wnbVar2.setChecked(z10);
                                        we2 we2Var4 = ve2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = we2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        hm.V3(we2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, bq1.n(i7, "/10"), !we2Var.B0);
                    wnbVar.setIcon(we2Var.b0() ? R.drawable.permission_locked : 0);
                } else if (i == we2Var.O0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    wnbVar.d(nd6.M0(2131752322, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    wnbVar.a(new Runnable(this) { // from class: ue2
                        public final /* synthetic */ ve2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            wnb wnbVar2 = wnbVar;
                            ve2 ve2Var = this.b;
                            switch (b22) {
                                case 0:
                                    we2 we2Var2 = ve2Var.e;
                                    if (wnbVar2.isEnabled()) {
                                        if (!we2Var2.b0()) {
                                            boolean z7 = wnbVar2.d.h;
                                            wnbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = we2Var2.P;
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
                                            hm.V3(we2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(we2Var2.getParentActivity());
                                            String M0 = nd6.M0(2131743342, null);
                                            ie ieVar = alertDialog$Builder.a;
                                            ieVar.S = M0;
                                            ieVar.U = nd6.M0(2131743340, null);
                                            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                            ieVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (wnbVar2.isEnabled()) {
                                        boolean z8 = wnbVar2.d.h;
                                        wnbVar2.setChecked(z8);
                                        we2 we2Var3 = ve2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = we2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        hm.V3(we2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (wnbVar2.isEnabled()) {
                                        boolean z10 = wnbVar2.d.h;
                                        wnbVar2.setChecked(z10);
                                        we2 we2Var4 = ve2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = we2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        hm.V3(we2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, bq1.n(i9, "/3"), !we2Var.P0);
                } else if (i == we2Var.T0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    wnbVar.d(nd6.L0(2131752321), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    wnbVar.a(new Runnable(this) { // from class: ue2
                        public final /* synthetic */ ve2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            wnb wnbVar2 = wnbVar;
                            ve2 ve2Var = this.b;
                            switch (b22) {
                                case 0:
                                    we2 we2Var2 = ve2Var.e;
                                    if (wnbVar2.isEnabled()) {
                                        if (!we2Var2.b0()) {
                                            boolean z7 = wnbVar2.d.h;
                                            wnbVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = we2Var2.P;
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
                                            hm.V3(we2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(we2Var2.getParentActivity());
                                            String M0 = nd6.M0(2131743342, null);
                                            ie ieVar = alertDialog$Builder.a;
                                            ieVar.S = M0;
                                            ieVar.U = nd6.M0(2131743340, null);
                                            alertDialog$Builder.j(nd6.M0(2131747526, null), null);
                                            ieVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (wnbVar2.isEnabled()) {
                                        boolean z8 = wnbVar2.d.h;
                                        wnbVar2.setChecked(z8);
                                        we2 we2Var3 = ve2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = we2Var3.N;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        hm.V3(we2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (wnbVar2.isEnabled()) {
                                        boolean z10 = wnbVar2.d.h;
                                        wnbVar2.setChecked(z10);
                                        we2 we2Var4 = ve2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = we2Var4.N;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        hm.V3(we2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, bq1.n(i11, "/3"), !we2Var.U0);
                } else if (i == we2Var.X) {
                    wnbVar.c(nd6.L0(2131748418), we2Var.L, true);
                    wnbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == we2Var.Y) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            wnbVar.c(nd6.L0(2131751900), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            wnbVar.c(nd6.L0(2131751257), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            wnbVar.c(nd6.L0(2131751256), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            wnbVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == we2Var.z0) {
                            wnbVar.setEnabled((we2Var.P.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        wnbVar.c(nd6.L0(z3 ? 2131751900 : 2131743339), (we2Var.P.change_info || tL_chatBannedRights.change_info) ? false : true, we2Var.n0 != -1);
                        wnbVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == we2Var.Z) {
                    wnbVar.c(nd6.L0(2131751245), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        wnbVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.b0) {
                    if (nec.v(user)) {
                        wnbVar.c(nd6.L0(z4 ? 2131751260 : 2131751259), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        wnbVar.c(nd6.L0(2131751223), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        wnbVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.a0) {
                    wnbVar.c(nd6.L0(2131751247), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        wnbVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.c0) {
                    wnbVar.c(nd6.L0(2131751252), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        wnbVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.d0) {
                    if (z4) {
                        wnbVar.c(nd6.L0(2131751254), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        wnbVar.c(nd6.L0(2131751249), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        wnbVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.e0) {
                    wnbVar.c(nd6.L0(2131751264), z5 && tL_chatAdminRights2.add_admins, (we2Var.g0 != -1 && z4) || we2Var.f0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        wnbVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.f0) {
                    wnbVar.c(nd6.L0(2131751236), z5 && tL_chatAdminRights2.anonymous, we2Var.n0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        wnbVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.l0) {
                    String L0 = nd6.L0(2131751243);
                    TLRPC.ChatFull chatFull = we2Var.y;
                    if (chatFull != null && user != null) {
                        if ((we2Var.r ? we2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            wnbVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                wnbVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    wnbVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.g0) {
                    wnbVar.c(nd6.L0(z3 ? 2131751901 : 2131751261), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        wnbVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.o0) {
                    wnbVar.c(nd6.L0(2131751899), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        wnbVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.L0) {
                    wnbVar.c(nd6.L0(2131744526), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        wnbVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == we2Var.n0) {
                    if (i3 == 0) {
                        wnbVar.c(nd6.L0(2131748414), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        wnbVar.c(nd6.L0(2131751633), (we2Var.P.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        wnbVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            wnbVar.c(nd6.L0(2131748414), z5 && tL_chatAdminRights2.manage_topics, z2);
                            wnbVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == we2Var.h0) {
                    if (i3 == 0) {
                        if (de2.P(3, chat)) {
                            wnbVar.c(nd6.L0(2131751263), tL_chatAdminRights2.invite_users, true);
                        } else {
                            wnbVar.c(nd6.L0(2131751262), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        wnbVar.c(nd6.L0(2131743334), (we2Var.P.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        wnbVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            wnbVar.c(nd6.L0(2131751262), z5 && tL_chatAdminRights2.invite_users, true);
                            wnbVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == we2Var.i0) {
                    if (i3 == 0 || i3 == 2) {
                        wnbVar.c(nd6.L0(2131751246), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            wnbVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        wnbVar.c(nd6.L0(2131743315), (we2Var.P.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        wnbVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == we2Var.j0) {
                    if (i3 == 0 || i3 == 2) {
                        wnbVar.c(nd6.L0(2131751250), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            wnbVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        wnbVar.c(nd6.L0(2131743336), (we2Var.P.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        wnbVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == we2Var.z0) {
                    wnbVar.c(nd6.L0(2131743314), (we2Var.P.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    wnbVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                kfa kfaVar = (kfa) view;
                if (i3 != 2 || (i != we2Var.p0 && i != we2Var.x0)) {
                    kfaVar.setAlpha(1.0f);
                    break;
                } else {
                    kfaVar.setAlpha(we2Var.K);
                    break;
                }
                break;
            case 6:
                dob dobVar = (dob) view;
                if (i == we2Var.N0) {
                    int i12 = we2Var.P.until_date;
                    dobVar.c(nd6.M0(2131743337, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? nd6.M0(2131743307, null) : nd6.v(we2Var.P.until_date), false);
                    break;
                }
                break;
            case 7:
                lk8 lk8Var = (lk8) view;
                String M0 = (nec.D(user) && we2Var.x.creator) ? nd6.M0(2131752365, null) : nd6.M0(2131752463, null);
                this.d = true;
                lk8Var.getTextView().setEnabled(we2Var.J || we2Var.x.creator);
                lk8Var.getTextView().setSingleLine(true);
                lk8Var.getTextView().setImeOptions(6);
                lk8Var.o(we2Var.T, M0, false);
                this.d = false;
                break;
            case 10:
                ai2 ai2Var = (ai2) view;
                boolean z7 = ai2Var.getTag() != null && ((Integer) ai2Var.getTag()).intValue() == i;
                ai2Var.setTag(Integer.valueOf(i));
                if (i != we2Var.I0) {
                    if (i != we2Var.K0) {
                        if (i != we2Var.J0) {
                            if (i != we2Var.C0) {
                                if (i != we2Var.D0) {
                                    if (i != we2Var.k0) {
                                        if (i != we2Var.E0) {
                                            if (i != we2Var.F0) {
                                                if (i != we2Var.G0) {
                                                    if (i != we2Var.H0) {
                                                        if (i != we2Var.Q0) {
                                                            if (i != we2Var.R0) {
                                                                if (i != we2Var.S0) {
                                                                    if (i != we2Var.V0) {
                                                                        if (i != we2Var.W0) {
                                                                            if (i == we2Var.X0) {
                                                                                ai2Var.e(nd6.M0(2131751253, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            ai2Var.e(nd6.M0(2131751251, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        ai2Var.e(nd6.M0(2131751244, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    ai2Var.e(nd6.M0(2131751254, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                ai2Var.e(nd6.M0(2131751252, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            ai2Var.e(nd6.M0(2131751245, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        ai2Var.e(nd6.M0(2131745302, null), "", (we2Var.P.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        ai2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    ai2Var.e(nd6.M0(2131745299, null), "", (we2Var.P.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    ai2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                ai2Var.e(nd6.M0(2131745305, null), "", (we2Var.P.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                ai2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            ai2Var.e(nd6.M0(2131745304, null), "", (we2Var.P.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            ai2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        ai2Var.e(nd6.M0(2131743310, null), "", (we2Var.P.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        ai2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    ai2Var.e(nd6.M0(2131745300, null), "", (we2Var.P.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    ai2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                ai2Var.e(nd6.M0(2131745303, null), "", (we2Var.P.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                ai2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            ai2Var.e(nd6.M0(2131745298, null), "", (we2Var.P.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            ai2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = nd6.M0(2131743335, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = we2Var.P;
                        ai2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        ai2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    ai2Var.e(nd6.M0(2131745301, null), "", (we2Var.P.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    ai2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((tmb) view).a(we2Var.w, we2Var.T, i3 == 0, false, new zf2(this, (byte) 22));
                break;
        }
    }

    @Override // aa9
    public final xa9 x(ViewGroup viewGroup, int i) {
        View wdcVar;
        View fh5Var;
        int i2;
        wqb wqbVar;
        Context context = this.c;
        we2 we2Var = this.e;
        switch (i) {
            case 0:
                wdcVar = new wdc(context, null);
                asb.h(brb.d6, null, wdcVar);
                break;
            case 1:
                wdcVar = new job(context);
                break;
            case 2:
            default:
                wdcVar = new rpb(context);
                asb.h(brb.d6, null, wdcVar);
                break;
            case 3:
                fh5Var = new fh5(this.c, brb.L6, 21, 15, true, null);
                asb.h(brb.d6, null, fh5Var);
                wdcVar = fh5Var;
                break;
            case 4:
            case 9:
                wdcVar = new wnb(context);
                asb.h(brb.d6, null, wdcVar);
                break;
            case 5:
                wdcVar = new kfa(context, (mk9) null);
                break;
            case 6:
                wdcVar = new dob(null, context, false);
                asb.h(brb.d6, null, wdcVar);
                break;
            case 7:
                lk8 lk8Var = new lk8(context, 0, null, null);
                asb.h(brb.d6, null, lk8Var);
                lk8Var.c(new b7(this, (byte) 13));
                wdcVar = lk8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                we2Var.d = frameLayout;
                int i3 = brb.a7;
                asb.h(i3, null, frameLayout);
                we2Var.e = new FrameLayout(context);
                jo joVar = new jo(context, true, false, false);
                we2Var.f = joVar;
                joVar.setTypeface(hm.o());
                we2Var.f.setTextColor(-1);
                we2Var.f.setTextSize(hm.L(14.0f));
                we2Var.f.setGravity(17);
                jo joVar2 = we2Var.f;
                StringBuilder sb = new StringBuilder(nd6.M0(2131754452, null));
                sb.append(" ");
                sb.append(nd6.M0(we2Var.L ? 2131754451 : 2131754450, null));
                joVar2.setText(sb.toString());
                we2Var.e.addView(we2Var.f, dve.e(-2, -2, 17));
                we2Var.e.setBackground(sqb.f(brb.Fi, 4.0f));
                we2Var.e.setOnClickListener(new l81(this, (byte) 15));
                we2Var.d.addView(we2Var.e, dve.d(-1, 48.0f, op7.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                we2Var.d.setLayoutParams(new ja9(-1, -2));
                View view = new View(context);
                asb.h(i3, null, view);
                we2Var.d.setClipChildren(false);
                we2Var.d.setClipToPadding(false);
                we2Var.d.addView(view, dve.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                wdcVar = we2Var.d;
                break;
            case 10:
                ai2 ai2Var = new ai2(this.c, 4, 21, false, we2Var.getResourceProvider());
                ai2Var.setPad(1);
                ai2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                ai2Var.getCheckBoxRound().b(brb.V6, brb.g7, brb.k7);
                ai2Var.setEnabled(true);
                asb.h(brb.d6, null, ai2Var);
                wdcVar = ai2Var;
                break;
            case 11:
                i2 = ((e) we2Var).currentAccount;
                long j = -we2Var.s;
                wqbVar = ((e) we2Var).resourceProvider;
                fh5Var = new tmb(i2, j, wqbVar, this.c);
                wdcVar = fh5Var;
                break;
        }
        return new e99(wdcVar);
    }

    @Override // aa9
    public final void y(xa9 xa9Var) {
        int b = xa9Var.b();
        we2 we2Var = this.e;
        if (b == we2Var.v0) {
            we2Var.r0(xa9Var.a);
        }
    }

    @Override // aa9
    public final void z(xa9 xa9Var) {
        int b = xa9Var.b();
        we2 we2Var = this.e;
        if (b != we2Var.w0 || we2Var.getParentActivity() == null) {
            return;
        }
        hm.t1(we2Var.getParentActivity().getCurrentFocus());
    }
}
