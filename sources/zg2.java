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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zg2 extends an9 {
    public final Context c;
    public boolean d;
    public final /* synthetic */ ah2 e;

    public zg2(ah2 ah2Var, Context context) {
        this.e = ah2Var;
        if (ah2Var.H == 2) {
            C(true);
        }
        this.c = context;
    }

    @Override // an9
    public final boolean D(co9 co9Var) {
        TLRPC.Chat chat;
        int i = co9Var.f;
        ah2 ah2Var = this.e;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = ah2Var.T;
        int i2 = ah2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = ah2Var.R;
        if (!ah2Var.x.creator || ((i2 != 0 && (i2 != 2 || !ah2Var.O)) || i != 4 || co9Var.b() != ah2Var.i0)) {
            if (!ah2Var.M) {
                return false;
            }
            if ((i2 == 0 || i2 == 2) && i == 4) {
                int b = co9Var.b();
                if (b == ah2Var.a0) {
                    if (!tL_chatAdminRights.add_admins && ((chat = ah2Var.x) == null || !chat.creator)) {
                        return false;
                    }
                } else {
                    if (i2 == 2 && !ah2Var.O) {
                        return false;
                    }
                    if (b == ah2Var.b0) {
                        if (!tL_chatAdminRights.change_info) {
                            return false;
                        }
                        if (tL_chatBannedRights != null && !tL_chatBannedRights.change_info && !ah2Var.I) {
                            return false;
                        }
                    } else {
                        if (b == ah2Var.c0) {
                            return tL_chatAdminRights.post_messages;
                        }
                        if (b == ah2Var.d0) {
                            return tL_chatAdminRights.manage_direct_messages;
                        }
                        if (b == ah2Var.e0) {
                            return tL_chatAdminRights.manage_welcome_messages;
                        }
                        if (b == ah2Var.f0) {
                            return tL_chatAdminRights.edit_messages;
                        }
                        if (b == ah2Var.g0) {
                            return tL_chatAdminRights.delete_messages;
                        }
                        if (b == ah2Var.O0) {
                            return tL_chatAdminRights.manage_call;
                        }
                        if (b == ah2Var.h0) {
                            return tL_chatAdminRights.add_admins;
                        }
                        if (b == ah2Var.i0) {
                            return tL_chatAdminRights.anonymous;
                        }
                        if (b == ah2Var.j0) {
                            return tL_chatAdminRights.ban_users;
                        }
                        if (b == ah2Var.k0) {
                            return tL_chatAdminRights.invite_users;
                        }
                        if (b == ah2Var.l0) {
                            if (!tL_chatAdminRights.pin_messages) {
                                return false;
                            }
                            if (tL_chatBannedRights != null && !tL_chatBannedRights.pin_messages) {
                                return false;
                            }
                        } else {
                            if (b == ah2Var.m0) {
                                return tL_chatAdminRights.manage_ranks;
                            }
                            if (b == ah2Var.q0) {
                                return tL_chatAdminRights.manage_topics;
                            }
                            if (b == ah2Var.Y0) {
                                return tL_chatAdminRights.post_stories;
                            }
                            if (b == ah2Var.Z0) {
                                return tL_chatAdminRights.edit_stories;
                            }
                            if (b == ah2Var.a1) {
                                return tL_chatAdminRights.delete_stories;
                            }
                            if (b == ah2Var.r0) {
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

    @Override // gn9
    public final int b() {
        return this.e.Z;
    }

    @Override // gn9
    public final long c(int i) {
        ah2 ah2Var = this.e;
        if (ah2Var.H != 2) {
            return -1L;
        }
        if (i == ah2Var.a0) {
            return 1L;
        }
        if (i == ah2Var.b0) {
            return 2L;
        }
        if (i == ah2Var.c0) {
            return 3L;
        }
        if (i == ah2Var.f0) {
            return 4L;
        }
        if (i == ah2Var.g0) {
            return 5L;
        }
        if (i == ah2Var.h0) {
            return 6L;
        }
        if (i == ah2Var.i0) {
            return 7L;
        }
        if (i == ah2Var.j0) {
            return 8L;
        }
        if (i == ah2Var.k0) {
            return 9L;
        }
        if (i == ah2Var.l0) {
            return 10L;
        }
        if (i == ah2Var.s0) {
            return 11L;
        }
        if (i == ah2Var.t0) {
            return 12L;
        }
        if (i == ah2Var.u0) {
            return 13L;
        }
        if (i == ah2Var.v0) {
            return 14L;
        }
        if (i == ah2Var.w0) {
            return 15L;
        }
        if (i == ah2Var.x0) {
            return 16L;
        }
        if (i == ah2Var.y0) {
            return 17L;
        }
        if (i == ah2Var.z0) {
            return 18L;
        }
        if (i == ah2Var.A0) {
            return 19L;
        }
        if (i == ah2Var.C0) {
            return 20L;
        }
        if (i == ah2Var.F0) {
            return 21L;
        }
        if (i == ah2Var.L0) {
            return 22L;
        }
        if (i == ah2Var.M0) {
            return 23L;
        }
        if (i == ah2Var.N0) {
            return 24L;
        }
        if (i == ah2Var.O0) {
            return 25L;
        }
        if (i == ah2Var.P0) {
            return 26L;
        }
        if (i == ah2Var.Q0) {
            return 27L;
        }
        if (i == ah2Var.B0) {
            return 28L;
        }
        if (i == ah2Var.q0) {
            return 29L;
        }
        if (i == ah2Var.G0) {
            return 30L;
        }
        if (i == ah2Var.I0) {
            return 31L;
        }
        if (i == ah2Var.H0) {
            return 32L;
        }
        if (i == ah2Var.J0) {
            return 33L;
        }
        if (i == ah2Var.K0) {
            return 34L;
        }
        if (i == ah2Var.D0) {
            return 35L;
        }
        if (i == ah2Var.R0) {
            return 36L;
        }
        if (i == ah2Var.T0) {
            return 37L;
        }
        if (i == ah2Var.U0) {
            return 38L;
        }
        if (i == ah2Var.V0) {
            return 39L;
        }
        if (i == ah2Var.W0) {
            return 40L;
        }
        if (i == ah2Var.Y0) {
            return 41L;
        }
        if (i == ah2Var.Z0) {
            return 42L;
        }
        if (i == ah2Var.a1) {
            return 43L;
        }
        if (i == ah2Var.d0) {
            return 44L;
        }
        if (i == ah2Var.m0) {
            return 45L;
        }
        if (i == ah2Var.n0) {
            return 46L;
        }
        if (i == ah2Var.o0) {
            return 47L;
        }
        if (i == ah2Var.p0) {
            return 48L;
        }
        if (i == ah2Var.r0) {
            return 49L;
        }
        return i == ah2Var.e0 ? 50L : 0L;
    }

    @Override // gn9
    public final int d(int i) {
        ah2 ah2Var = this.e;
        if (i == ah2Var.L0 || i == ah2Var.N0 || i == ah2Var.M0 || i == ah2Var.F0 || i == ah2Var.G0 || i == ah2Var.I0 || i == ah2Var.H0 || i == ah2Var.K0 || i == ah2Var.J0 || i == ah2Var.n0 || i == ah2Var.T0 || i == ah2Var.U0 || i == ah2Var.V0 || i == ah2Var.Y0 || i == ah2Var.Z0 || i == ah2Var.a1) {
            return 10;
        }
        if (i == ah2Var.D0 || i == ah2Var.R0 || i == ah2Var.W0) {
            return 9;
        }
        if (i == 0) {
            return 0;
        }
        if (i == 1 || i == ah2Var.s0 || i == ah2Var.u0 || i == ah2Var.P0 || i == ah2Var.w0) {
            return 5;
        }
        if (i == 2 || i == ah2Var.y0) {
            return 3;
        }
        if (i == ah2Var.b0 || i == ah2Var.c0 || i == ah2Var.d0 || i == ah2Var.f0 || i == ah2Var.g0 || i == ah2Var.h0 || i == ah2Var.j0 || i == ah2Var.k0 || i == ah2Var.l0 || i == ah2Var.m0 || i == ah2Var.C0 || i == ah2Var.i0 || i == ah2Var.O0 || i == ah2Var.a0 || i == ah2Var.q0 || i == ah2Var.o0 || i == ah2Var.r0 || i == ah2Var.e0) {
            return 4;
        }
        if (i == ah2Var.v0 || i == ah2Var.A0 || i == ah2Var.p0) {
            return 1;
        }
        if (i == ah2Var.Q0) {
            return 6;
        }
        if (i == ah2Var.z0) {
            return 11;
        }
        return i == ah2Var.B0 ? 8 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:286:0x08ff  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x06b2  */
    /* JADX WARN: Type inference failed for: r4v118, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v124, types: [boolean, int] */
    @Override // gn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(co9 co9Var, int i) {
        int i2;
        boolean z;
        ah2 ah2Var = this.e;
        boolean z2 = ah2Var.Y;
        boolean z3 = ah2Var.J;
        boolean z4 = ah2Var.I;
        TLRPC.User user = ah2Var.w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights = ah2Var.R;
        int i3 = ah2Var.H;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = ah2Var.Q;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = ah2Var.T;
        int i4 = co9Var.f;
        View view = co9Var.a;
        switch (i4) {
            case 0:
                ((vtc) view).a(i3 == 2 ? on6.L0(2131753143) : null, user);
                break;
            case 1:
                r3c r3cVar = (r3c) view;
                if (i != ah2Var.p0) {
                    if (i != ah2Var.v0) {
                        if (i == ah2Var.A0) {
                            r3cVar.setText(i3 == 0 ? on6.Z(2131751265, (muc.D(user) && ah2Var.x.creator) ? on6.L0(2131752391) : on6.L0(2131752489)) : on6.Z(2131751235, muc.r(user)));
                            break;
                        }
                    } else {
                        r3cVar.setText(on6.L0(2131751284));
                        break;
                    }
                } else {
                    r3cVar.setText(on6.L0(2131751268));
                    break;
                }
                break;
            case 2:
                z4c z4cVar = (z4c) view;
                if (i != ah2Var.t0) {
                    if (i == ah2Var.x0) {
                        TextView textView = z4cVar.getTextView();
                        int i5 = j6c.A6;
                        m7c.X(textView, i5, null);
                        z4cVar.setTag(Integer.valueOf(i5));
                        if (!z4) {
                            z4cVar.b(on6.L0(2131751274), false);
                            break;
                        } else {
                            z4cVar.b(on6.L0(2131751281), false);
                            break;
                        }
                    }
                } else {
                    TextView textView2 = z4cVar.getTextView();
                    int i6 = j6c.j7;
                    m7c.X(textView2, i6, null);
                    z4cVar.setTag(Integer.valueOf(i6));
                    if (i3 != 0) {
                        if (i3 == 1) {
                            z4cVar.b(on6.L0(2131743246), false);
                            break;
                        }
                    } else {
                        z4cVar.b(on6.L0(2131751264), false);
                        break;
                    }
                }
                break;
            case 3:
                qq5 qq5Var = (qq5) view;
                if (i != 2) {
                    if (i == ah2Var.y0) {
                        qq5Var.setText(on6.L0(2131751266));
                        break;
                    }
                } else if (i3 != 2 && (user == null || !user.bot)) {
                    if (i3 != 0) {
                        if (i3 == 1) {
                            qq5Var.setText(on6.L0(2131743245));
                            break;
                        }
                    } else {
                        qq5Var.setText(on6.L0(2131751248));
                        break;
                    }
                } else {
                    qq5Var.setText(on6.L0(2131752964));
                    break;
                }
                break;
            case 4:
            case 9:
                final e3c e3cVar = (e3c) view;
                boolean z5 = i3 != 2 || ah2Var.O;
                TLRPC.Chat chat = ah2Var.x;
                boolean z6 = chat != null && chat.creator;
                if (i == ah2Var.D0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = ah2Var.S;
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
                    e3cVar.d(on6.M0(2131743212, null), i7 > 0, true, true);
                    Locale locale = Locale.US;
                    final byte b = 0;
                    e3cVar.a(new Runnable(this) { // from class: yg2
                        public final /* synthetic */ zg2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b2 = b;
                            e3c e3cVar2 = e3cVar;
                            zg2 zg2Var = this.b;
                            switch (b2) {
                                case 0:
                                    ah2 ah2Var2 = zg2Var.e;
                                    if (e3cVar2.isEnabled()) {
                                        if (!ah2Var2.i0()) {
                                            boolean z7 = e3cVar2.d.h;
                                            e3cVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = ah2Var2.S;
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
                                            cm.Y3(ah2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ah2Var2.getParentActivity());
                                            String M0 = on6.M0(2131743241, null);
                                            ee eeVar = alertDialog$Builder.a;
                                            eeVar.V = M0;
                                            eeVar.X = on6.M0(2131743239, null);
                                            alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                            eeVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (e3cVar2.isEnabled()) {
                                        boolean z8 = e3cVar2.d.h;
                                        e3cVar2.setChecked(z8);
                                        ah2 ah2Var3 = zg2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = ah2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        cm.Y3(ah2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (e3cVar2.isEnabled()) {
                                        boolean z10 = e3cVar2.d.h;
                                        e3cVar2.setChecked(z10);
                                        ah2 ah2Var4 = zg2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = ah2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        cm.Y3(ah2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, fr1.o(i7, "/10"), !ah2Var.E0);
                    e3cVar.setIcon(ah2Var.i0() ? R.drawable.permission_locked : 0);
                } else if (i == ah2Var.R0) {
                    ?? r4 = tL_chatAdminRights2.post_messages;
                    int i8 = r4;
                    if (tL_chatAdminRights2.edit_messages) {
                        i8 = r4 + 1;
                    }
                    int i9 = i8;
                    if (tL_chatAdminRights2.delete_messages) {
                        i9 = i8 + 1;
                    }
                    e3cVar.d(on6.M0(2131752348, null), i9 > 0, true, true);
                    Locale locale2 = Locale.US;
                    final byte b2 = 1;
                    e3cVar.a(new Runnable(this) { // from class: yg2
                        public final /* synthetic */ zg2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b2;
                            e3c e3cVar2 = e3cVar;
                            zg2 zg2Var = this.b;
                            switch (b22) {
                                case 0:
                                    ah2 ah2Var2 = zg2Var.e;
                                    if (e3cVar2.isEnabled()) {
                                        if (!ah2Var2.i0()) {
                                            boolean z7 = e3cVar2.d.h;
                                            e3cVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = ah2Var2.S;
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
                                            cm.Y3(ah2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ah2Var2.getParentActivity());
                                            String M0 = on6.M0(2131743241, null);
                                            ee eeVar = alertDialog$Builder.a;
                                            eeVar.V = M0;
                                            eeVar.X = on6.M0(2131743239, null);
                                            alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                            eeVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (e3cVar2.isEnabled()) {
                                        boolean z8 = e3cVar2.d.h;
                                        e3cVar2.setChecked(z8);
                                        ah2 ah2Var3 = zg2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = ah2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        cm.Y3(ah2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (e3cVar2.isEnabled()) {
                                        boolean z10 = e3cVar2.d.h;
                                        e3cVar2.setChecked(z10);
                                        ah2 ah2Var4 = zg2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = ah2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        cm.Y3(ah2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, fr1.o(i9, "/3"), !ah2Var.S0);
                } else if (i == ah2Var.W0) {
                    ?? r42 = tL_chatAdminRights2.post_stories;
                    int i10 = r42;
                    if (tL_chatAdminRights2.edit_stories) {
                        i10 = r42 + 1;
                    }
                    int i11 = i10;
                    if (tL_chatAdminRights2.delete_stories) {
                        i11 = i10 + 1;
                    }
                    e3cVar.d(on6.L0(2131752347), i11 > 0, true, true);
                    Locale locale3 = Locale.US;
                    final byte b3 = 2;
                    e3cVar.a(new Runnable(this) { // from class: yg2
                        public final /* synthetic */ zg2 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b22 = b3;
                            e3c e3cVar2 = e3cVar;
                            zg2 zg2Var = this.b;
                            switch (b22) {
                                case 0:
                                    ah2 ah2Var2 = zg2Var.e;
                                    if (e3cVar2.isEnabled()) {
                                        if (!ah2Var2.i0()) {
                                            boolean z7 = e3cVar2.d.h;
                                            e3cVar2.setChecked(!z7);
                                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = ah2Var2.S;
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
                                            cm.Y3(ah2Var2.b);
                                            break;
                                        } else {
                                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ah2Var2.getParentActivity());
                                            String M0 = on6.M0(2131743241, null);
                                            ee eeVar = alertDialog$Builder.a;
                                            eeVar.V = M0;
                                            eeVar.X = on6.M0(2131743239, null);
                                            alertDialog$Builder.j(on6.M0(2131747437, null), null);
                                            eeVar.show();
                                            break;
                                        }
                                    }
                                    break;
                                case 1:
                                    if (e3cVar2.isEnabled()) {
                                        boolean z8 = e3cVar2.d.h;
                                        e3cVar2.setChecked(z8);
                                        ah2 ah2Var3 = zg2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights3 = ah2Var3.Q;
                                        boolean z9 = !z8;
                                        tL_chatAdminRights3.post_messages = z9;
                                        tL_chatAdminRights3.edit_messages = z9;
                                        tL_chatAdminRights3.delete_messages = z9;
                                        cm.Y3(ah2Var3.b);
                                        break;
                                    }
                                    break;
                                default:
                                    if (e3cVar2.isEnabled()) {
                                        boolean z10 = e3cVar2.d.h;
                                        e3cVar2.setChecked(z10);
                                        ah2 ah2Var4 = zg2Var.e;
                                        TLRPC.TL_chatAdminRights tL_chatAdminRights4 = ah2Var4.Q;
                                        boolean z11 = !z10;
                                        tL_chatAdminRights4.post_stories = z11;
                                        tL_chatAdminRights4.edit_stories = z11;
                                        tL_chatAdminRights4.delete_stories = z11;
                                        cm.Y3(ah2Var4.b);
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, fr1.o(i11, "/3"), !ah2Var.X0);
                } else if (i == ah2Var.a0) {
                    e3cVar.c(on6.L0(2131748378), ah2Var.O, true);
                    e3cVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                } else if (i == ah2Var.b0) {
                    if (i3 == 0 || i3 == 2) {
                        if (z3) {
                            e3cVar.c(on6.L0(2131751926), z5 && tL_chatAdminRights2.change_info, true);
                        } else if (z4) {
                            e3cVar.c(on6.L0(2131751283), z5 && tL_chatAdminRights2.change_info, true);
                        } else {
                            e3cVar.c(on6.L0(2131751282), (z5 && tL_chatAdminRights2.change_info) || !tL_chatBannedRights.change_info, true);
                        }
                        i2 = 2;
                        if (i3 == 2) {
                            e3cVar.setIcon((tL_chatAdminRights.change_info || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2 && i == ah2Var.C0) {
                            e3cVar.setEnabled((ah2Var.S.view_messages || tL_chatBannedRights.view_messages) ? false : true);
                            break;
                        }
                    } else if (i3 == 1) {
                        e3cVar.c(on6.L0(z3 ? 2131751926 : 2131743238), (ah2Var.S.change_info || tL_chatBannedRights.change_info) ? false : true, ah2Var.q0 != -1);
                        e3cVar.setIcon(tL_chatBannedRights.change_info ? R.drawable.permission_locked : 0);
                    }
                } else if (i == ah2Var.c0) {
                    e3cVar.c(on6.L0(2131751271), z5 && tL_chatAdminRights2.post_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        e3cVar.setIcon((tL_chatAdminRights.post_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.e0) {
                    if (muc.v(user)) {
                        e3cVar.c(on6.L0(z4 ? 2131751286 : 2131751285), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    } else {
                        e3cVar.c(on6.L0(2131751249), z5 && tL_chatAdminRights2.manage_welcome_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        e3cVar.setIcon((tL_chatAdminRights.manage_welcome_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.d0) {
                    e3cVar.c(on6.L0(2131751273), z5 && tL_chatAdminRights2.manage_direct_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        e3cVar.setIcon((tL_chatAdminRights.manage_direct_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.f0) {
                    e3cVar.c(on6.L0(2131751278), z5 && tL_chatAdminRights2.edit_messages, true);
                    i2 = 2;
                    if (i3 == 2) {
                        e3cVar.setIcon((tL_chatAdminRights.edit_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.g0) {
                    if (z4) {
                        e3cVar.c(on6.L0(2131751280), z5 && tL_chatAdminRights2.delete_messages, true);
                    } else {
                        e3cVar.c(on6.L0(2131751275), z5 && tL_chatAdminRights2.delete_messages, true);
                    }
                    i2 = 2;
                    if (i3 == 2) {
                        e3cVar.setIcon((tL_chatAdminRights.delete_messages || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.h0) {
                    e3cVar.c(on6.L0(2131751290), z5 && tL_chatAdminRights2.add_admins, (ah2Var.j0 != -1 && z4) || ah2Var.i0 != -1);
                    i2 = 2;
                    if (i3 == 2) {
                        e3cVar.setIcon((tL_chatAdminRights.add_admins || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.i0) {
                    e3cVar.c(on6.L0(2131751262), z5 && tL_chatAdminRights2.anonymous, ah2Var.q0 != -1 || z2);
                    i2 = 2;
                    if (i3 == 2) {
                        e3cVar.setIcon((tL_chatAdminRights.anonymous || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.o0) {
                    String L0 = on6.L0(2131751269);
                    TLRPC.ChatFull chatFull = ah2Var.y;
                    if (chatFull != null && user != null) {
                        if ((ah2Var.r ? ah2Var.n : chatFull.guard_bot_id) == user.id) {
                            z = true;
                            e3cVar.c(L0, z, false);
                            i2 = 2;
                            if (i3 == 2) {
                                e3cVar.setIcon(0);
                            }
                            if (i3 == i2) {
                            }
                        }
                    }
                    z = false;
                    e3cVar.c(L0, z, false);
                    i2 = 2;
                    if (i3 == 2) {
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.j0) {
                    e3cVar.c(on6.L0(z3 ? 2131751927 : 2131751287), z5 && tL_chatAdminRights2.ban_users, !z3);
                    i2 = 2;
                    if (i3 == 2) {
                        e3cVar.setIcon((tL_chatAdminRights.ban_users || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.r0) {
                    e3cVar.c(on6.L0(2131751925), z5 && tL_chatAdminRights2.manage_linked_peers, true);
                    i2 = 2;
                    if (i3 == 2) {
                        e3cVar.setIcon((tL_chatAdminRights.manage_linked_peers || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.O0) {
                    e3cVar.c(on6.L0(2131744425), z5 && tL_chatAdminRights2.manage_call, true);
                    i2 = 2;
                    if (i3 == 2) {
                        e3cVar.setIcon((tL_chatAdminRights.manage_call || z6) ? 0 : R.drawable.permission_locked);
                    }
                    if (i3 == i2) {
                    }
                } else if (i == ah2Var.q0) {
                    if (i3 == 0) {
                        e3cVar.c(on6.L0(2131748374), z5 && tL_chatAdminRights2.manage_topics, z2);
                    } else if (i3 == 1) {
                        e3cVar.c(on6.L0(2131751659), (ah2Var.S.manage_topics || tL_chatBannedRights.manage_topics) ? false : true, z2);
                        e3cVar.setIcon(tL_chatBannedRights.manage_topics ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            e3cVar.c(on6.L0(2131748374), z5 && tL_chatAdminRights2.manage_topics, z2);
                            e3cVar.setIcon((tL_chatAdminRights.manage_topics || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == ah2Var.k0) {
                    if (i3 == 0) {
                        if (dg2.P(3, chat)) {
                            e3cVar.c(on6.L0(2131751289), tL_chatAdminRights2.invite_users, true);
                        } else {
                            e3cVar.c(on6.L0(2131751288), tL_chatAdminRights2.invite_users, true);
                        }
                    } else if (i3 == 1) {
                        e3cVar.c(on6.L0(2131743233), (ah2Var.S.invite_users || tL_chatBannedRights.invite_users) ? false : true, true);
                        e3cVar.setIcon(tL_chatBannedRights.invite_users ? R.drawable.permission_locked : 0);
                    } else {
                        i2 = 2;
                        if (i3 == 2) {
                            e3cVar.c(on6.L0(2131751288), z5 && tL_chatAdminRights2.invite_users, true);
                            e3cVar.setIcon((tL_chatAdminRights.invite_users || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    }
                } else if (i == ah2Var.l0) {
                    if (i3 == 0 || i3 == 2) {
                        e3cVar.c(on6.L0(2131751272), (z5 && tL_chatAdminRights2.pin_messages) || !tL_chatBannedRights.pin_messages, true);
                        i2 = 2;
                        if (i3 == 2) {
                            e3cVar.setIcon((tL_chatAdminRights.pin_messages || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        e3cVar.c(on6.L0(2131743214), (ah2Var.S.pin_messages || tL_chatBannedRights.pin_messages) ? false : true, true);
                        e3cVar.setIcon(tL_chatBannedRights.pin_messages ? R.drawable.permission_locked : 0);
                    }
                } else if (i == ah2Var.m0) {
                    if (i3 == 0 || i3 == 2) {
                        e3cVar.c(on6.L0(2131751276), z5 && tL_chatAdminRights2.manage_ranks, true);
                        i2 = 2;
                        if (i3 == 2) {
                            e3cVar.setIcon((tL_chatAdminRights.manage_ranks || z6) ? 0 : R.drawable.permission_locked);
                        }
                        if (i3 == i2) {
                        }
                    } else if (i3 == 1) {
                        e3cVar.c(on6.L0(2131743235), (ah2Var.S.edit_rank || tL_chatBannedRights.edit_rank) ? false : true, true);
                        e3cVar.setIcon(tL_chatBannedRights.edit_rank ? R.drawable.permission_locked : 0);
                    }
                } else if (i == ah2Var.C0) {
                    e3cVar.c(on6.L0(2131743213), (ah2Var.S.send_plain || tL_chatBannedRights.send_plain) ? false : true, true);
                    e3cVar.setIcon(tL_chatBannedRights.send_plain ? R.drawable.permission_locked : 0);
                }
                i2 = 2;
                if (i3 == i2) {
                }
                break;
            case 5:
                aua auaVar = (aua) view;
                if (i3 != 2 || (i != ah2Var.s0 && i != ah2Var.A0)) {
                    auaVar.setAlpha(1.0f);
                    break;
                } else {
                    auaVar.setAlpha(ah2Var.N);
                    break;
                }
                break;
            case 6:
                l3c l3cVar = (l3c) view;
                if (i == ah2Var.Q0) {
                    int i12 = ah2Var.S.until_date;
                    l3cVar.c(on6.M0(2131743236, null), (i12 == 0 || Math.abs(((long) i12) - (System.currentTimeMillis() / 1000)) > 315360000) ? on6.M0(2131743206, null) : on6.v(ah2Var.S.until_date), false);
                    break;
                }
                break;
            case 7:
                nx8 nx8Var = (nx8) view;
                String M0 = (muc.D(user) && ah2Var.x.creator) ? on6.M0(2131752391, null) : on6.M0(2131752489, null);
                this.d = true;
                nx8Var.getTextView().setEnabled(ah2Var.M || ah2Var.x.creator);
                nx8Var.getTextView().setSingleLine(true);
                nx8Var.getTextView().setImeOptions(6);
                nx8Var.o(ah2Var.W, M0, false);
                this.d = false;
                break;
            case 10:
                gk2 gk2Var = (gk2) view;
                boolean z7 = gk2Var.getTag() != null && ((Integer) gk2Var.getTag()).intValue() == i;
                gk2Var.setTag(Integer.valueOf(i));
                if (i != ah2Var.L0) {
                    if (i != ah2Var.N0) {
                        if (i != ah2Var.M0) {
                            if (i != ah2Var.F0) {
                                if (i != ah2Var.G0) {
                                    if (i != ah2Var.n0) {
                                        if (i != ah2Var.H0) {
                                            if (i != ah2Var.I0) {
                                                if (i != ah2Var.J0) {
                                                    if (i != ah2Var.K0) {
                                                        if (i != ah2Var.T0) {
                                                            if (i != ah2Var.U0) {
                                                                if (i != ah2Var.V0) {
                                                                    if (i != ah2Var.Y0) {
                                                                        if (i != ah2Var.Z0) {
                                                                            if (i == ah2Var.a1) {
                                                                                gk2Var.e(on6.M0(2131751279, null), "", tL_chatAdminRights2.delete_stories, true, z7);
                                                                                break;
                                                                            }
                                                                        } else {
                                                                            gk2Var.e(on6.M0(2131751277, null), "", tL_chatAdminRights2.edit_stories, true, z7);
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        gk2Var.e(on6.M0(2131751270, null), "", tL_chatAdminRights2.post_stories, true, z7);
                                                                        break;
                                                                    }
                                                                } else {
                                                                    gk2Var.e(on6.M0(2131751280, null), "", tL_chatAdminRights2.delete_messages, true, z7);
                                                                    break;
                                                                }
                                                            } else {
                                                                gk2Var.e(on6.M0(2131751278, null), "", tL_chatAdminRights2.edit_messages, true, z7);
                                                                break;
                                                            }
                                                        } else {
                                                            gk2Var.e(on6.M0(2131751271, null), "", tL_chatAdminRights2.post_messages, true, z7);
                                                            break;
                                                        }
                                                    } else {
                                                        gk2Var.e(on6.M0(2131745204, null), "", (ah2Var.S.send_roundvideos || tL_chatBannedRights.send_roundvideos) ? false : true, true, z7);
                                                        gk2Var.setIcon(tL_chatBannedRights.send_roundvideos ? R.drawable.permission_locked : 0);
                                                        break;
                                                    }
                                                } else {
                                                    gk2Var.e(on6.M0(2131745201, null), "", (ah2Var.S.send_voices || tL_chatBannedRights.send_voices) ? false : true, true, z7);
                                                    gk2Var.setIcon(tL_chatBannedRights.send_voices ? R.drawable.permission_locked : 0);
                                                    break;
                                                }
                                            } else {
                                                gk2Var.e(on6.M0(2131745207, null), "", (ah2Var.S.send_docs || tL_chatBannedRights.send_docs) ? false : true, true, z7);
                                                gk2Var.setIcon(tL_chatBannedRights.send_docs ? R.drawable.permission_locked : 0);
                                                break;
                                            }
                                        } else {
                                            gk2Var.e(on6.M0(2131745206, null), "", (ah2Var.S.send_audios || tL_chatBannedRights.send_audios) ? false : true, true, z7);
                                            gk2Var.setIcon(tL_chatBannedRights.send_audios ? R.drawable.permission_locked : 0);
                                            break;
                                        }
                                    } else {
                                        gk2Var.e(on6.M0(2131743209, null), "", (ah2Var.S.send_reactions || tL_chatBannedRights.send_reactions) ? false : true, true, false);
                                        gk2Var.setIcon(tL_chatBannedRights.send_reactions ? R.drawable.permission_locked : 0);
                                        break;
                                    }
                                } else {
                                    gk2Var.e(on6.M0(2131745202, null), "", (ah2Var.S.send_videos || tL_chatBannedRights.send_videos) ? false : true, true, z7);
                                    gk2Var.setIcon(tL_chatBannedRights.send_videos ? R.drawable.permission_locked : 0);
                                    break;
                                }
                            } else {
                                gk2Var.e(on6.M0(2131745205, null), "", (ah2Var.S.send_photos || tL_chatBannedRights.send_photos) ? false : true, true, z7);
                                gk2Var.setIcon(tL_chatBannedRights.send_photos ? R.drawable.permission_locked : 0);
                                break;
                            }
                        } else {
                            gk2Var.e(on6.M0(2131745200, null), "", (ah2Var.S.send_polls || tL_chatBannedRights.send_polls) ? false : true, true, z7);
                            gk2Var.setIcon(tL_chatBannedRights.send_polls ? R.drawable.permission_locked : 0);
                            break;
                        }
                    } else {
                        String M02 = on6.M0(2131743234, null);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = ah2Var.S;
                        gk2Var.e(M02, "", (tL_chatBannedRights3.embed_links || tL_chatBannedRights.embed_links || tL_chatBannedRights3.send_plain || tL_chatBannedRights.send_plain) ? false : true, true, z7);
                        gk2Var.setIcon(tL_chatBannedRights.embed_links ? R.drawable.permission_locked : 0);
                        break;
                    }
                } else {
                    gk2Var.e(on6.M0(2131745203, null), "", (ah2Var.S.send_stickers || tL_chatBannedRights.send_stickers) ? false : true, true, z7);
                    gk2Var.setIcon(tL_chatBannedRights.send_stickers ? R.drawable.permission_locked : 0);
                    break;
                }
                break;
            case 11:
                ((a2c) view).a(ah2Var.w, ah2Var.W, i3 == 0, false, new di2(this, (byte) 22));
                break;
        }
    }

    @Override // gn9
    public final co9 x(ViewGroup viewGroup, int i) {
        View vtcVar;
        View qq5Var;
        int i2;
        f6c f6cVar;
        Context context = this.c;
        ah2 ah2Var = this.e;
        switch (i) {
            case 0:
                vtcVar = new vtc(context, null);
                m7c.h(j6c.X5, null, vtcVar);
                break;
            case 1:
                vtcVar = new r3c(context);
                break;
            case 2:
            default:
                vtcVar = new z4c(context);
                m7c.h(j6c.X5, null, vtcVar);
                break;
            case 3:
                qq5Var = new qq5(this.c, j6c.F6, 21, 15, true, null);
                m7c.h(j6c.X5, null, qq5Var);
                vtcVar = qq5Var;
                break;
            case 4:
            case 9:
                vtcVar = new e3c(context);
                m7c.h(j6c.X5, null, vtcVar);
                break;
            case 5:
                vtcVar = new aua(context, (le9) null);
                break;
            case 6:
                vtcVar = new l3c(null, context, false);
                m7c.h(j6c.X5, null, vtcVar);
                break;
            case 7:
                nx8 nx8Var = new nx8(context, 0, null, null);
                m7c.h(j6c.X5, null, nx8Var);
                nx8Var.d(new d7(this, (byte) 11));
                vtcVar = nx8Var;
                break;
            case 8:
                FrameLayout frameLayout = new FrameLayout(context);
                ah2Var.d = frameLayout;
                int i3 = j6c.U6;
                m7c.h(i3, null, frameLayout);
                ah2Var.e = new FrameLayout(context);
                ko koVar = new ko(context, true, false, false);
                ah2Var.f = koVar;
                koVar.setTypeface(cm.o());
                ah2Var.f.setTextColor(-1);
                ah2Var.f.setTextSize(cm.M(14.0f));
                ah2Var.f.setGravity(17);
                ko koVar2 = ah2Var.f;
                StringBuilder sb = new StringBuilder(on6.M0(2131754452, null));
                sb.append(" ");
                sb.append(on6.M0(ah2Var.O ? 2131754451 : 2131754450, null));
                koVar2.setText(sb.toString());
                ah2Var.e.addView(ah2Var.f, zdf.e(-2, -2, 17));
                ah2Var.e.setBackground(b6c.f(j6c.xi, 4.0f));
                ah2Var.e.setOnClickListener(new o91(this, (byte) 15));
                ah2Var.d.addView(ah2Var.e, zdf.d(-1, 48.0f, v18.D1, 14.0f, 28.0f, 14.0f, 14.0f));
                ah2Var.d.setLayoutParams(new on9(-1, -2));
                View view = new View(context);
                m7c.h(i3, null, view);
                ah2Var.d.setClipChildren(false);
                ah2Var.d.setClipToPadding(false);
                ah2Var.d.addView(view, zdf.d(-1, 800.0f, 87, 0.0f, 0.0f, 0.0f, -800.0f));
                vtcVar = ah2Var.d;
                break;
            case 10:
                gk2 gk2Var = new gk2(this.c, 4, 21, false, ah2Var.getResourceProvider());
                gk2Var.setPad(1);
                gk2Var.getCheckBoxRound().setDrawBackgroundAsArc(14);
                gk2Var.getCheckBoxRound().b(j6c.P6, j6c.a7, j6c.e7);
                gk2Var.setEnabled(true);
                m7c.h(j6c.X5, null, gk2Var);
                vtcVar = gk2Var;
                break;
            case 11:
                i2 = ((e) ah2Var).currentAccount;
                long j = -ah2Var.s;
                f6cVar = ((e) ah2Var).resourceProvider;
                qq5Var = new a2c(i2, j, f6cVar, this.c);
                vtcVar = qq5Var;
                break;
        }
        return new lm9(vtcVar);
    }

    @Override // gn9
    public final void y(co9 co9Var) {
        int b = co9Var.b();
        ah2 ah2Var = this.e;
        if (b == ah2Var.y0) {
            ah2Var.y0(co9Var.a);
        }
    }

    @Override // gn9
    public final void z(co9 co9Var) {
        int b = co9Var.b();
        ah2 ah2Var = this.e;
        if (b != ah2Var.z0 || ah2Var.getParentActivity() == null) {
            return;
        }
        cm.w1(ah2Var.getParentActivity().getCurrentFocus());
    }
}
