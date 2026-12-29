// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vh2 extends e implements ax7 {
    public int A0;
    public boolean A1;
    public int B0;
    public boolean B1;
    public int C0;
    public long C1;
    public int D0;
    public long D1;
    public int E0;
    public boolean E1;
    public int F0;
    public lp4 F1;
    public int G0;
    public RadialProgressView G1;
    public TLRPC.TL_chatBannedRights H;
    public int H0;
    public int H1;
    public final ArrayList I;
    public int I0;
    public int I1;
    public final ArrayList J;
    public int J0;
    public final ArrayList K;
    public int K0;
    public boolean L;
    public boolean L0;
    public boolean M;
    public int M0;
    public final sp6 N;
    public int N0;
    public final sp6 O;
    public int O0;
    public final sp6 P;
    public int P0;
    public long Q;
    public int Q0;
    public final int R;
    public int R0;
    public final boolean S;
    public int S0;
    public boolean T;
    public int T0;
    public boolean U;
    public int U0;
    public int V;
    public int V0;
    public int W;
    public int W0;
    public int X;
    public int X0;
    public int Y;
    public int Y0;
    public int Z;
    public int Z0;
    public rh2 a;
    public int a0;
    public int a1;
    public scb b;
    public int b0;
    public int b1;
    public ov c;
    public int c0;
    public int c1;
    public jh2 d;
    public int d0;
    public int d1;
    public uh2 e;
    public int e0;
    public int e1;
    public nva f;
    public int f0;
    public int f1;
    public int g0;
    public int g1;
    public UndoView h;
    public int h0;
    public final int h1;
    public int i0;
    public int i1;
    public int j0;
    public int j1;
    public int k0;
    public int k1;
    public int l0;
    public int l1;
    public int m0;
    public int m1;
    public bxb n;
    public int n0;
    public int n1;
    public int o0;
    public boolean o1;
    public int p0;
    public oh2 p1;
    public int q0;
    public final boolean q1;
    public dxb r;
    public int r0;
    public boolean r1;
    public final boolean s;
    public int s0;
    public int s1;
    public int t0;
    public int t1;
    public int u0;
    public boolean u1;
    public int v0;
    public int v1;
    public final boolean w;
    public int w0;
    public final boolean w1;
    public final boolean x;
    public int x0;
    public final boolean x1;
    public final String y;
    public int y0;
    public boolean y1;
    public boolean z0;
    public boolean z1;

    public vh2(Bundle bundle) {
        super(bundle);
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        this.H = new TLRPC.TL_chatBannedRights();
        this.I = new ArrayList();
        this.J = new ArrayList();
        this.K = new ArrayList();
        this.N = new sp6();
        this.O = new sp6();
        this.P = new sp6();
        this.C1 = 10L;
        this.D1 = 10L;
        this.Q = this.arguments.getLong("chat_id");
        this.R = this.arguments.getInt(TeXSymbolParser.TYPE_ATTR);
        this.S = this.arguments.getBoolean("transfer");
        this.q1 = this.arguments.getBoolean("open_search");
        this.h1 = this.arguments.getInt("selectType");
        bxb O0 = getMessagesController().O0(Long.valueOf(this.Q));
        this.n = O0;
        boolean z = false;
        if (O0 != null && (tL_chatBannedRights = O0.default_banned_rights) != null) {
            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.H;
            tL_chatBannedRights2.view_messages = tL_chatBannedRights.view_messages;
            tL_chatBannedRights2.send_stickers = tL_chatBannedRights.send_stickers;
            boolean z2 = tL_chatBannedRights.send_media;
            tL_chatBannedRights2.send_media = z2;
            tL_chatBannedRights2.embed_links = tL_chatBannedRights.embed_links;
            tL_chatBannedRights2.send_messages = tL_chatBannedRights.send_messages;
            tL_chatBannedRights2.send_games = tL_chatBannedRights.send_games;
            tL_chatBannedRights2.send_inline = tL_chatBannedRights.send_inline;
            tL_chatBannedRights2.send_gifs = tL_chatBannedRights.send_gifs;
            tL_chatBannedRights2.pin_messages = tL_chatBannedRights.pin_messages;
            tL_chatBannedRights2.edit_rank = tL_chatBannedRights.edit_rank;
            tL_chatBannedRights2.send_reactions = tL_chatBannedRights.send_reactions;
            tL_chatBannedRights2.send_polls = tL_chatBannedRights.send_polls;
            tL_chatBannedRights2.invite_users = tL_chatBannedRights.invite_users;
            tL_chatBannedRights2.manage_topics = tL_chatBannedRights.manage_topics;
            tL_chatBannedRights2.change_info = tL_chatBannedRights.change_info;
            tL_chatBannedRights2.manage_linked_peers = tL_chatBannedRights.manage_linked_peers;
            boolean z3 = tL_chatBannedRights.send_photos;
            tL_chatBannedRights2.send_photos = z3;
            boolean z4 = tL_chatBannedRights.send_videos;
            tL_chatBannedRights2.send_videos = z4;
            boolean z5 = tL_chatBannedRights.send_roundvideos;
            tL_chatBannedRights2.send_roundvideos = z5;
            boolean z6 = tL_chatBannedRights.send_audios;
            tL_chatBannedRights2.send_audios = z6;
            boolean z7 = tL_chatBannedRights.send_voices;
            tL_chatBannedRights2.send_voices = z7;
            boolean z8 = tL_chatBannedRights.send_docs;
            tL_chatBannedRights2.send_docs = z8;
            tL_chatBannedRights2.send_plain = tL_chatBannedRights.send_plain;
            if (!z2 && z8 && z7 && z6 && z5 && z4 && z3) {
                tL_chatBannedRights2.send_photos = false;
                tL_chatBannedRights2.send_videos = false;
                tL_chatBannedRights2.send_roundvideos = false;
                tL_chatBannedRights2.send_audios = false;
                tL_chatBannedRights2.send_voices = false;
                tL_chatBannedRights2.send_docs = false;
            }
        }
        this.y = qe2.D(this.H);
        boolean Y = qe2.Y(this.n);
        this.w = Y;
        if (qe2.T(this.n) && !this.n.megagroup && !Y) {
            z = true;
        }
        this.s = z;
        this.x = qe2.c0(this.n);
        bxb bxbVar = this.n;
        if (bxbVar != null) {
            boolean z9 = bxbVar.signatures;
            this.y1 = z9;
            this.w1 = z9;
            boolean z10 = bxbVar.signature_profiles;
            this.z1 = z10;
            this.x1 = z10;
        }
    }

    public static int s0(TLObject tLObject) {
        if ((tLObject instanceof TLRPC.TL_channelParticipantCreator) || (tLObject instanceof TLRPC.TL_channelParticipantSelf)) {
            return 0;
        }
        return ((tLObject instanceof TLRPC.TL_channelParticipantAdmin) || (tLObject instanceof TLRPC.TL_channelParticipant)) ? 1 : 2;
    }

    public static int v0(int i) {
        if (i == 1) {
            return 5;
        }
        if (i == 2) {
            return 10;
        }
        if (i == 3) {
            return 30;
        }
        if (i == 4) {
            return 60;
        }
        if (i == 5) {
            return ex7.W4;
        }
        if (i == 6) {
            return 900;
        }
        return i == 7 ? 3600 : 0;
    }

    public static int w0(TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        int i = !tL_chatBannedRights.send_photos ? 1 : 0;
        if (!tL_chatBannedRights.send_videos) {
            i++;
        }
        if (!tL_chatBannedRights.send_stickers) {
            i++;
        }
        if (!tL_chatBannedRights.send_audios) {
            i++;
        }
        if (!tL_chatBannedRights.send_docs) {
            i++;
        }
        if (!tL_chatBannedRights.send_voices) {
            i++;
        }
        if (!tL_chatBannedRights.send_roundvideos) {
            i++;
        }
        if (!tL_chatBannedRights.embed_links && !tL_chatBannedRights.send_plain) {
            i++;
        }
        if (!tL_chatBannedRights.send_polls) {
            i++;
        }
        return !tL_chatBannedRights.send_reactions ? i + 1 : i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A0(int i, View view) {
        dxb dxbVar;
        dxb dxbVar2;
        View m;
        TLObject tLObject;
        long j;
        long j2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        String str;
        boolean z;
        TLObject tLObject2;
        int i2;
        boolean w;
        TLRPC.TL_chatAdminRights tL_chatAdminRights2;
        final byte b = 0;
        final byte b2 = 1;
        boolean z2 = this.c.getAdapter() == this.a;
        int i3 = this.k1;
        sp6 sp6Var = this.N;
        sp6 sp6Var2 = this.P;
        boolean z3 = this.s;
        int i4 = this.R;
        if (i == i3) {
            boolean z4 = !this.y1;
            this.y1 = z4;
            ((tie) view).setChecked(z4);
            nm.a4(this.c);
            ph2 I0 = I0();
            N0();
            L0(I0);
            this.a.g(this.m1);
        } else if (i == this.l1) {
            boolean z5 = !this.z1;
            this.z1 = z5;
            ((tie) view).setChecked(z5);
            nm.a4(this.c);
            ph2 I02 = I0();
            N0();
            L0(I02);
            this.a.g(this.m1);
        } else if (i == this.q0) {
            boolean z6 = !this.B1;
            this.B1 = z6;
            ((tie) view).setChecked(z6);
            nm.a4(this.c);
            ph2 I03 = I0();
            N0();
            L0(I03);
            this.a.g(this.q0);
        } else if (z2) {
            if (y0(i)) {
                oi2 oi2Var = (oi2) view;
                if (i == this.Y) {
                    this.H.send_photos = !r14.send_photos;
                } else if (i == this.Z) {
                    this.H.send_videos = !r14.send_videos;
                } else if (i == this.a0) {
                    TLRPC.TL_chatBannedRights tL_chatBannedRights2 = this.H;
                    boolean z7 = !tL_chatBannedRights2.send_stickers;
                    tL_chatBannedRights2.send_inline = z7;
                    tL_chatBannedRights2.send_gifs = z7;
                    tL_chatBannedRights2.send_games = z7;
                    tL_chatBannedRights2.send_stickers = z7;
                } else if (i == this.b0) {
                    this.H.send_audios = !r14.send_audios;
                } else if (i == this.c0) {
                    this.H.send_docs = !r14.send_docs;
                } else if (i == this.d0) {
                    this.H.send_voices = !r14.send_voices;
                } else if (i == this.e0) {
                    this.H.send_roundvideos = !r14.send_roundvideos;
                } else if (i == this.f0) {
                    if (this.H.send_plain && (m = this.d.m(this.W)) != null) {
                        nm.G3(m);
                        oy0.H.a();
                        return;
                    } else {
                        this.H.embed_links = !r14.embed_links;
                    }
                } else if (i == this.g0) {
                    this.H.send_polls = !r14.send_polls;
                } else if (i == this.n0) {
                    this.H.send_reactions = !r14.send_reactions;
                }
                oi2Var.c(!oi2Var.b(), true);
                nm.a4(this.c);
                ph2 I04 = I0();
                N0();
                L0(I04);
            } else if (i == this.T0) {
                sie sieVar = (sie) view;
                boolean z8 = !sieVar.d.h;
                this.u1 = z8;
                sieVar.setChecked(z8);
                nm.a4(this.c);
                ph2 I05 = I0();
                N0();
                L0(I05);
            } else {
                if (i == this.C0) {
                    if (i4 == 0 || i4 == 3) {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", this.Q);
                        bundle.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle.putInt("selectType", i4 == 0 ? 2 : 3);
                        vh2 vh2Var = new vh2(bundle);
                        vh2Var.J0(this.r);
                        TLRPC.TL_chatBannedRights tL_chatBannedRights3 = this.H;
                        if (tL_chatBannedRights3 != null) {
                            vh2Var.H = tL_chatBannedRights3;
                        }
                        vh2Var.p1 = new lh2(this);
                        presentFragment(vh2Var);
                        return;
                    }
                    if (i4 == 1) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("chat_id", this.Q);
                        bundle2.putInt(TeXSymbolParser.TYPE_ATTR, 2);
                        bundle2.putInt("selectType", 1);
                        vh2 vh2Var2 = new vh2(bundle2);
                        vh2Var2.p1 = new mh2(this);
                        vh2Var2.J0(this.r);
                        presentFragment(vh2Var2);
                        return;
                    }
                    if (i4 == 2) {
                        Bundle m2 = eu2.m("addToGroup", true);
                        m2.putLong(z3 ? "channelId" : "chatId", this.n.id);
                        lj5 lj5Var = new lj5(m2);
                        lj5Var.M = this.r;
                        if (sp6Var2 != null && sp6Var2.m() != 0) {
                            sp6Var = sp6Var2;
                        }
                        lj5Var.N = sp6Var;
                        lj5Var.y = new nh2(this, lj5Var);
                        presentFragment(lj5Var);
                        return;
                    }
                    return;
                }
                if (i == this.y0) {
                    presentFragment(new kh1(this.n));
                    return;
                }
                if (i == this.A0) {
                    final pie pieVar = (pie) view;
                    dxb dxbVar3 = this.r;
                    if (dxbVar3 != null && !dxbVar3.antispam && u0() < getMessagesController().r4.I1.f()) {
                        h50.w(fj6.G(getMessagesController().r4.I1.f(), "ChannelAntiSpamForbidden", new Object[0]), v41.b0(this), R.raw.msg_antispam, 36);
                        return;
                    }
                    if (this.r == null || !qe2.y(13, this.n) || this.z0) {
                        return;
                    }
                    this.z0 = true;
                    final boolean z9 = this.r.antispam;
                    lud ludVar = new lud();
                    ludVar.channel = getMessagesController().j1(this.Q);
                    dxb dxbVar4 = this.r;
                    boolean z10 = !dxbVar4.antispam;
                    dxbVar4.antispam = z10;
                    ludVar.enabled = z10;
                    pieVar.setChecked(z10);
                    pieVar.getCheckBox().setIcon((qe2.y(13, this.n) && ((dxbVar2 = this.r) == null || dxbVar2.antispam || u0() >= getMessagesController().r4.I1.f())) ? 0 : R.drawable.permission_locked);
                    getConnectionsManager().sendRequest(ludVar, new RequestDelegate(this) { // from class: zg2
                        public final /* synthetic */ vh2 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error) {
                            byte b3 = b;
                            final boolean z11 = z9;
                            final pie pieVar2 = pieVar;
                            final vh2 vh2Var3 = this.b;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    if (tLObject3 != null) {
                                        vh2Var3.getMessagesController().d4((y1d) tLObject3, false);
                                        vh2Var3.getMessagesController().g4(vh2Var3.r);
                                    }
                                    if (tL_error != null) {
                                        vh2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                                            nm.h3(new Runnable() { // from class: ah2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    dxb dxbVar5;
                                                    dxb dxbVar6;
                                                    byte b5 = b4;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z12 = z11;
                                                    pie pieVar3 = pieVar2;
                                                    vh2 vh2Var4 = vh2Var3;
                                                    switch (b5) {
                                                        case 0:
                                                            if (vh2Var4.getParentActivity() != null) {
                                                                vh2Var4.r.antispam = z12;
                                                                pieVar3.setChecked(z12);
                                                                Switch checkBox = pieVar3.getCheckBox();
                                                                if (qe2.y(13, vh2Var4.n) && ((dxbVar5 = vh2Var4.r) == null || !dxbVar5.antispam || vh2Var4.u0() >= vh2Var4.getMessagesController().r4.I1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox.setIcon(i5);
                                                                eu2.v("UnknownError", 2131743294, v41.b0(vh2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (vh2Var4.getParentActivity() != null) {
                                                                vh2Var4.r.participants_hidden = z12;
                                                                pieVar3.setChecked(z12);
                                                                Switch checkBox2 = pieVar3.getCheckBox();
                                                                if (qe2.y(2, vh2Var4.n) && ((dxbVar6 = vh2Var4.r) == null || !dxbVar6.participants_hidden || vh2Var4.u0() >= vh2Var4.getMessagesController().r4.J1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                eu2.v("UnknownError", 2131743294, v41.b0(vh2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    vh2Var3.z0 = false;
                                    break;
                                default:
                                    if (tLObject3 != null) {
                                        vh2Var3.getMessagesController().d4((y1d) tLObject3, false);
                                        vh2Var3.getMessagesController().g4(vh2Var3.r);
                                    }
                                    if (tL_error != null) {
                                        vh2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                                            final byte b5 = 1;
                                            nm.h3(new Runnable() { // from class: ah2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    dxb dxbVar5;
                                                    dxb dxbVar6;
                                                    byte b52 = b5;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z12 = z11;
                                                    pie pieVar3 = pieVar2;
                                                    vh2 vh2Var4 = vh2Var3;
                                                    switch (b52) {
                                                        case 0:
                                                            if (vh2Var4.getParentActivity() != null) {
                                                                vh2Var4.r.antispam = z12;
                                                                pieVar3.setChecked(z12);
                                                                Switch checkBox = pieVar3.getCheckBox();
                                                                if (qe2.y(13, vh2Var4.n) && ((dxbVar5 = vh2Var4.r) == null || !dxbVar5.antispam || vh2Var4.u0() >= vh2Var4.getMessagesController().r4.I1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox.setIcon(i5);
                                                                eu2.v("UnknownError", 2131743294, v41.b0(vh2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (vh2Var4.getParentActivity() != null) {
                                                                vh2Var4.r.participants_hidden = z12;
                                                                pieVar3.setChecked(z12);
                                                                Switch checkBox2 = pieVar3.getCheckBox();
                                                                if (qe2.y(2, vh2Var4.n) && ((dxbVar6 = vh2Var4.r) == null || !dxbVar6.participants_hidden || vh2Var4.u0() >= vh2Var4.getMessagesController().r4.J1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                eu2.v("UnknownError", 2131743294, v41.b0(vh2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    vh2Var3.L0 = false;
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (i == this.M0) {
                    final pie pieVar2 = (pie) view;
                    if (u0() < getMessagesController().r4.J1.f()) {
                        h50.w(fj6.G(getMessagesController().r4.J1.f(), "ChannelHiddenMembersForbidden", new Object[0]), v41.b0(this), R.raw.contacts_sync_off, 36);
                        return;
                    }
                    if (this.r == null || !qe2.y(2, this.n) || this.L0) {
                        return;
                    }
                    this.L0 = true;
                    final boolean z11 = this.r.participants_hidden;
                    qud qudVar = new qud();
                    qudVar.channel = getMessagesController().j1(this.Q);
                    dxb dxbVar5 = this.r;
                    boolean z12 = !dxbVar5.participants_hidden;
                    dxbVar5.participants_hidden = z12;
                    qudVar.enabled = z12;
                    pieVar2.setChecked(z12);
                    Switch checkBox = pieVar2.getCheckBox();
                    if (!qe2.y(2, this.n) || ((dxbVar = this.r) != null && !dxbVar.participants_hidden && u0() < getMessagesController().r4.J1.f())) {
                        b = 2131232544;
                    }
                    checkBox.setIcon(b);
                    getConnectionsManager().sendRequest(qudVar, new RequestDelegate(this) { // from class: zg2
                        public final /* synthetic */ vh2 b;

                        {
                            this.b = this;
                        }

                        @Override // org.telegram.tgnet.RequestDelegate
                        public final void run(TLObject tLObject3, TLRPC.TL_error tL_error) {
                            byte b3 = b2;
                            final boolean z112 = z11;
                            final pie pieVar22 = pieVar2;
                            final vh2 vh2Var3 = this.b;
                            final byte b4 = 0;
                            switch (b3) {
                                case 0:
                                    if (tLObject3 != null) {
                                        vh2Var3.getMessagesController().d4((y1d) tLObject3, false);
                                        vh2Var3.getMessagesController().g4(vh2Var3.r);
                                    }
                                    if (tL_error != null) {
                                        vh2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                                            nm.h3(new Runnable() { // from class: ah2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    dxb dxbVar52;
                                                    dxb dxbVar6;
                                                    byte b52 = b4;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z122 = z112;
                                                    pie pieVar3 = pieVar22;
                                                    vh2 vh2Var4 = vh2Var3;
                                                    switch (b52) {
                                                        case 0:
                                                            if (vh2Var4.getParentActivity() != null) {
                                                                vh2Var4.r.antispam = z122;
                                                                pieVar3.setChecked(z122);
                                                                Switch checkBox2 = pieVar3.getCheckBox();
                                                                if (qe2.y(13, vh2Var4.n) && ((dxbVar52 = vh2Var4.r) == null || !dxbVar52.antispam || vh2Var4.u0() >= vh2Var4.getMessagesController().r4.I1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                eu2.v("UnknownError", 2131743294, v41.b0(vh2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (vh2Var4.getParentActivity() != null) {
                                                                vh2Var4.r.participants_hidden = z122;
                                                                pieVar3.setChecked(z122);
                                                                Switch checkBox22 = pieVar3.getCheckBox();
                                                                if (qe2.y(2, vh2Var4.n) && ((dxbVar6 = vh2Var4.r) == null || !dxbVar6.participants_hidden || vh2Var4.u0() >= vh2Var4.getMessagesController().r4.J1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox22.setIcon(i5);
                                                                eu2.v("UnknownError", 2131743294, v41.b0(vh2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    vh2Var3.z0 = false;
                                    break;
                                default:
                                    if (tLObject3 != null) {
                                        vh2Var3.getMessagesController().d4((y1d) tLObject3, false);
                                        vh2Var3.getMessagesController().g4(vh2Var3.r);
                                    }
                                    if (tL_error != null) {
                                        vh2Var3.getClass();
                                        if (!"CHAT_NOT_MODIFIED".equals(tL_error.text)) {
                                            final byte b5 = 1;
                                            nm.h3(new Runnable() { // from class: ah2
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    dxb dxbVar52;
                                                    dxb dxbVar6;
                                                    byte b52 = b5;
                                                    int i5 = R.drawable.permission_locked;
                                                    boolean z122 = z112;
                                                    pie pieVar3 = pieVar22;
                                                    vh2 vh2Var4 = vh2Var3;
                                                    switch (b52) {
                                                        case 0:
                                                            if (vh2Var4.getParentActivity() != null) {
                                                                vh2Var4.r.antispam = z122;
                                                                pieVar3.setChecked(z122);
                                                                Switch checkBox2 = pieVar3.getCheckBox();
                                                                if (qe2.y(13, vh2Var4.n) && ((dxbVar52 = vh2Var4.r) == null || !dxbVar52.antispam || vh2Var4.u0() >= vh2Var4.getMessagesController().r4.I1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox2.setIcon(i5);
                                                                eu2.v("UnknownError", 2131743294, v41.b0(vh2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            if (vh2Var4.getParentActivity() != null) {
                                                                vh2Var4.r.participants_hidden = z122;
                                                                pieVar3.setChecked(z122);
                                                                Switch checkBox22 = pieVar3.getCheckBox();
                                                                if (qe2.y(2, vh2Var4.n) && ((dxbVar6 = vh2Var4.r) == null || !dxbVar6.participants_hidden || vh2Var4.u0() >= vh2Var4.getMessagesController().r4.J1.f())) {
                                                                    i5 = 0;
                                                                }
                                                                checkBox22.setIcon(i5);
                                                                eu2.v("UnknownError", 2131743294, v41.b0(vh2Var4), R.raw.error, 36);
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            });
                                        }
                                    }
                                    vh2Var3.L0 = false;
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (i == this.O0) {
                    if (this.n == null) {
                        return;
                    }
                    pie pieVar3 = (pie) view;
                    boolean d = pieVar3.d();
                    pieVar3.setChecked(!pieVar3.d());
                    qzd qzdVar = new qzd();
                    qzdVar.peer = mk7.o1(this.n);
                    bxb bxbVar = this.n;
                    if (bxbVar.default_banned_rights == null) {
                        bxbVar.default_banned_rights = new TLRPC.TL_chatBannedRights();
                    }
                    TLRPC.TL_chatBannedRights tL_chatBannedRights4 = this.n.default_banned_rights;
                    qzdVar.banned_rights = tL_chatBannedRights4;
                    tL_chatBannedRights4.edit_rank = !pieVar3.d();
                    getConnectionsManager().sendRequestTyped(qzdVar, new lc(b), new mg2(this, pieVar3, d, b2));
                } else {
                    if (i == this.E0) {
                        Bundle bundle3 = new Bundle();
                        bundle3.putLong("chat_id", this.Q);
                        bundle3.putInt(TeXSymbolParser.TYPE_ATTR, 0);
                        vh2 vh2Var3 = new vh2(bundle3);
                        vh2Var3.J0(this.r);
                        presentFragment(vh2Var3);
                        return;
                    }
                    if (i == this.w0) {
                        showDialog(new au1(this, getParentActivity(), this, (byte) 1));
                    } else {
                        if (i == this.D0) {
                            if (this.r != null) {
                                sr6 sr6Var = new sr6(this.Q, 0, 0L);
                                dxb dxbVar6 = this.r;
                                sr6Var.u0(dxbVar6, dxbVar6.exported_invite);
                                presentFragment(sr6Var);
                                return;
                            }
                            return;
                        }
                        if ((i > this.V && i <= Math.max(this.o0, this.j0)) || i == this.p0) {
                            sie sieVar2 = (sie) view;
                            boolean isEnabled = sieVar2.isEnabled();
                            Switch r4 = sieVar2.d;
                            if (isEnabled) {
                                if (r4.J != null) {
                                    if (qe2.t0(this.n) && (i == this.l0 || i == this.j0)) {
                                        mob.w(null, 2131751208, v41.b0(this), null);
                                        return;
                                    } else if (qe2.Z(this.currentAccount, this.Q) && (i == this.l0 || i == this.j0)) {
                                        mob.w(null, 2131751209, v41.b0(this), null);
                                        return;
                                    } else {
                                        mob.w("EditCantEditPermissions", 2131751210, v41.b0(this), null);
                                        return;
                                    }
                                }
                                if (i == this.X) {
                                    ph2 I06 = I0();
                                    this.o1 = !this.o1;
                                    nm.a4(this.c);
                                    L0(I06);
                                    return;
                                }
                                sieVar2.setChecked(!r4.h);
                                if (i == this.j0) {
                                    this.H.change_info = !r0.change_info;
                                    return;
                                }
                                if (i == this.p0) {
                                    this.H.manage_linked_peers = !r0.manage_linked_peers;
                                    return;
                                }
                                if (i == this.k0) {
                                    this.H.invite_users = !r0.invite_users;
                                    return;
                                }
                                if (i == this.o0) {
                                    this.H.manage_topics = !r0.manage_topics;
                                    return;
                                }
                                if (i == this.l0) {
                                    this.H.pin_messages = !r0.pin_messages;
                                    return;
                                }
                                if (i == this.m0) {
                                    this.H.edit_rank = !r0.edit_rank;
                                    return;
                                }
                                if (i == this.W) {
                                    this.H.send_plain = !r1.send_plain;
                                    int i5 = this.f0;
                                    if (i5 >= 0) {
                                        this.a.g(i5);
                                    }
                                    int i6 = this.X;
                                    if (i6 >= 0) {
                                        this.a.g(i6);
                                    }
                                    ph2 I07 = I0();
                                    N0();
                                    L0(I07);
                                    return;
                                }
                                if (i == this.X) {
                                    ph2 I08 = I0();
                                    this.o1 = !this.o1;
                                    nm.a4(this.c);
                                    L0(I08);
                                    return;
                                }
                                if (i == this.h0) {
                                    TLRPC.TL_chatBannedRights tL_chatBannedRights5 = this.H;
                                    boolean z13 = !tL_chatBannedRights5.send_stickers;
                                    tL_chatBannedRights5.send_inline = z13;
                                    tL_chatBannedRights5.send_gifs = z13;
                                    tL_chatBannedRights5.send_games = z13;
                                    tL_chatBannedRights5.send_stickers = z13;
                                    return;
                                }
                                if (i == this.i0) {
                                    this.H.embed_links = !r0.embed_links;
                                    return;
                                } else {
                                    if (i == this.g0) {
                                        this.H.send_polls = !r0.send_polls;
                                        return;
                                    }
                                    return;
                                }
                            }
                            return;
                        }
                    }
                }
            }
        }
        if (z2) {
            TLObject E = this.a.E(i);
            if (E instanceof k2d) {
                tLObject2 = E;
                j2 = ((k2d) E).id;
                str = "";
                z = true;
                tL_chatBannedRights = null;
                tL_chatAdminRights = null;
                if (j2 == 0) {
                    return;
                }
                int i7 = this.h1;
                if (i7 != 0) {
                    if (i7 != 3 && i7 != 1) {
                        if (qe2.T(this.n)) {
                            getMessagesController().e0(this.Q, getMessagesController().b2(Long.valueOf(j2)));
                            oh2 oh2Var = this.p1;
                            if (oh2Var != null) {
                                oh2Var.d(j2);
                            }
                            finishFragment();
                            return;
                        }
                        return;
                    }
                    if (i7 == 1 || !z || (!(tLObject2 instanceof TLRPC.TL_channelParticipantAdmin) && !(tLObject2 instanceof TLRPC.TL_chatParticipantAdmin))) {
                        F0(j2, tLObject2, tL_chatAdminRights, tL_chatBannedRights, str, z, i7 == 1 ? 0 : 1, i7 == 1 || i7 == 3);
                        return;
                    }
                    k2d b22 = getMessagesController().b2(Long.valueOf(j2));
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = fj6.M0(R.string.AppName, "AppName");
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.V = M0;
                    zeVar.X = fj6.a0("AdminWillBeRemoved", null, 2131754343, faf.r(b22));
                    alertDialog$Builder.j(fj6.M0(2131747363, "OK"), new qz1(this, b22, tLObject2, tL_chatAdminRights, tL_chatBannedRights, str, z));
                    alertDialog$Builder.g(fj6.M0(2131752532, "Cancel"), null);
                    showDialog(zeVar);
                    return;
                }
                if (i4 == 1) {
                    w = j2 != getUserConfig().e() && (this.n.creator || z);
                } else {
                    if (i4 == 0 || i4 == 3) {
                        i2 = 2;
                        w = qe2.w(2, this.n);
                        if (i4 != 0 || ((i4 != 1 && z3) || (i4 == i2 && i7 == 0))) {
                            if (j2 == getUserConfig().e()) {
                                Bundle bundle4 = new Bundle();
                                if (j2 > 0) {
                                    bundle4.putLong("user_id", j2);
                                } else {
                                    bundle4.putLong("chat_id", -j2);
                                }
                                presentFragment(new ProfileActivity(bundle4, null));
                                return;
                            }
                            return;
                        }
                        if (tL_chatBannedRights == null) {
                            tL_chatBannedRights = new TLRPC.TL_chatBannedRights();
                            tL_chatBannedRights.view_messages = true;
                            tL_chatBannedRights.send_stickers = true;
                            tL_chatBannedRights.send_media = true;
                            tL_chatBannedRights.send_photos = true;
                            tL_chatBannedRights.send_videos = true;
                            tL_chatBannedRights.send_roundvideos = true;
                            tL_chatBannedRights.send_audios = true;
                            tL_chatBannedRights.send_voices = true;
                            tL_chatBannedRights.send_docs = true;
                            tL_chatBannedRights.embed_links = true;
                            tL_chatBannedRights.send_plain = true;
                            tL_chatBannedRights.send_messages = true;
                            tL_chatBannedRights.send_games = true;
                            tL_chatBannedRights.send_inline = true;
                            tL_chatBannedRights.send_gifs = true;
                            tL_chatBannedRights.pin_messages = true;
                            tL_chatBannedRights.edit_rank = true;
                            tL_chatBannedRights.send_reactions = true;
                            tL_chatBannedRights.send_polls = true;
                            tL_chatBannedRights.invite_users = true;
                            tL_chatBannedRights.manage_topics = true;
                            tL_chatBannedRights.change_info = true;
                        }
                        mf2 mf2Var = new mf2(j2, this.Q, tL_chatAdminRights, this.H, tL_chatBannedRights, str, i4 == 1 ? 0 : 1, w, tLObject2 == null, null);
                        mf2Var.b1 = new ch2(this, tLObject2);
                        presentFragment(mf2Var);
                        return;
                    }
                    w = false;
                }
                i2 = 2;
                if (i4 != 0) {
                }
                if (j2 == getUserConfig().e()) {
                }
            } else {
                if (E instanceof TLRPC.ChannelParticipant) {
                    TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) E;
                    long G1 = dc7.G1(channelParticipant.peer);
                    TLRPC.TL_chatBannedRights tL_chatBannedRights6 = channelParticipant.banned_rights;
                    TLRPC.TL_chatAdminRights tL_chatAdminRights3 = channelParticipant.admin_rights;
                    String str2 = channelParticipant.rank;
                    boolean z14 = !((channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant instanceof TLRPC.TL_channelParticipantCreator)) || channelParticipant.can_edit;
                    if ((E instanceof TLRPC.TL_channelParticipantCreator) && (tL_chatAdminRights3 = ((TLRPC.TL_channelParticipantCreator) E).admin_rights) == null) {
                        tL_chatAdminRights3 = new TLRPC.TL_chatAdminRights();
                        tL_chatAdminRights3.manage_ranks = true;
                        tL_chatAdminRights3.add_admins = true;
                        tL_chatAdminRights3.pin_messages = true;
                        tL_chatAdminRights3.manage_topics = true;
                        tL_chatAdminRights3.invite_users = true;
                        tL_chatAdminRights3.ban_users = true;
                        tL_chatAdminRights3.delete_messages = true;
                        tL_chatAdminRights3.edit_messages = true;
                        tL_chatAdminRights3.post_messages = true;
                        tL_chatAdminRights3.change_info = true;
                        if (!z3) {
                            tL_chatAdminRights3.manage_call = true;
                        }
                    }
                    tL_chatAdminRights = tL_chatAdminRights3;
                    tL_chatBannedRights = tL_chatBannedRights6;
                    tLObject2 = E;
                    z = z14;
                    j2 = G1;
                    str = str2;
                } else if (E instanceof TLRPC.ChatParticipant) {
                    long j3 = ((TLRPC.ChatParticipant) E).user_id;
                    boolean z15 = this.n.creator;
                    if (E instanceof TLRPC.TL_chatParticipantCreator) {
                        tL_chatAdminRights2 = new TLRPC.TL_chatAdminRights();
                        tL_chatAdminRights2.manage_ranks = true;
                        tL_chatAdminRights2.add_admins = true;
                        tL_chatAdminRights2.pin_messages = true;
                        tL_chatAdminRights2.manage_topics = true;
                        tL_chatAdminRights2.invite_users = true;
                        tL_chatAdminRights2.ban_users = true;
                        tL_chatAdminRights2.delete_messages = true;
                        tL_chatAdminRights2.edit_messages = true;
                        tL_chatAdminRights2.post_messages = true;
                        tL_chatAdminRights2.change_info = true;
                        if (!z3) {
                            tL_chatAdminRights2.manage_call = true;
                        }
                    } else {
                        tL_chatAdminRights2 = null;
                    }
                    tL_chatAdminRights = tL_chatAdminRights2;
                    tL_chatBannedRights = null;
                    tLObject2 = E;
                    z = z15;
                    str = "";
                    j2 = j3;
                } else {
                    str = "";
                    z = false;
                    tL_chatBannedRights = null;
                    tL_chatAdminRights = null;
                    tLObject2 = E;
                    j2 = 0;
                }
                if (j2 == 0) {
                }
            }
        } else {
            TLObject E2 = this.e.E(i);
            if (E2 instanceof k2d) {
                k2d k2dVar = (k2d) E2;
                getMessagesController().n4(k2dVar, false, false);
                long j4 = k2dVar.id;
                int i8 = 0;
                while (true) {
                    if (i8 >= 3) {
                        tLObject = null;
                        break;
                    }
                    tLObject = (TLObject) (i8 == 0 ? sp6Var2 : i8 == 1 ? this.O : sp6Var).f(j4);
                    if (tLObject != null) {
                        break;
                    } else {
                        i8++;
                    }
                }
                j = j4;
            } else if ((E2 instanceof TLRPC.ChannelParticipant) || (E2 instanceof TLRPC.ChatParticipant)) {
                tLObject = E2;
                j = 0;
            } else {
                j = 0;
                tLObject = null;
            }
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                long G12 = dc7.G1(channelParticipant2.peer);
                boolean z16 = !((channelParticipant2 instanceof TLRPC.TL_channelParticipantAdmin) || (channelParticipant2 instanceof TLRPC.TL_channelParticipantCreator)) || channelParticipant2.can_edit;
                TLRPC.TL_chatBannedRights tL_chatBannedRights7 = channelParticipant2.banned_rights;
                tL_chatAdminRights = channelParticipant2.admin_rights;
                tL_chatBannedRights = tL_chatBannedRights7;
                tLObject2 = tLObject;
                str = channelParticipant2.rank;
                z = z16;
                j2 = G12;
            } else if (tLObject instanceof TLRPC.ChatParticipant) {
                long j5 = ((TLRPC.ChatParticipant) tLObject).user_id;
                z = this.n.creator;
                j2 = j5;
                str = "";
                tLObject2 = tLObject;
                tL_chatBannedRights = null;
                tL_chatAdminRights = null;
            } else {
                j2 = j;
                tL_chatBannedRights = null;
                tL_chatAdminRights = null;
                str = "";
                z = tLObject == null;
                tLObject2 = tLObject;
            }
            if (j2 == 0) {
            }
        }
    }

    public final /* synthetic */ void B0(long j) {
        if (j != 0) {
            this.Q = j;
            this.n = mk7.w1(this.currentAccount).O0(Long.valueOf(j));
            G0();
        }
    }

    public final void C0() {
        dxb dxbVar;
        tyb tybVar;
        if (this.T) {
            return;
        }
        int i = 0;
        this.M = false;
        this.L = false;
        boolean z = this.w;
        int i2 = this.R;
        sp6 sp6Var = this.O;
        ArrayList arrayList = this.J;
        sp6 sp6Var2 = this.P;
        ArrayList arrayList2 = this.K;
        sp6 sp6Var3 = this.N;
        ArrayList arrayList3 = this.I;
        if (z && i2 == 2) {
            this.T = false;
            arrayList3.clear();
            arrayList.clear();
            arrayList2.clear();
            sp6Var3.b();
            sp6Var2.b();
            sp6Var.b();
            HashMap hashMap = jx2.r(this.currentAccount).k0;
            ArrayList arrayList4 = jx2.r(this.currentAccount).l0;
            int size = arrayList4.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList4.get(i3);
                i3++;
                ArrayList arrayList5 = (ArrayList) hashMap.get((String) obj);
                int size2 = arrayList5.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList5.get(i4);
                    i4++;
                    arrayList3.add(getMessagesController().b2(Long.valueOf(((zzb) obj2).user_id)));
                }
            }
            N0();
            rh2 rh2Var = this.a;
            if (rh2Var != null) {
                rh2Var.f();
                return;
            }
            return;
        }
        if (qe2.T(this.n)) {
            this.T = true;
            scb scbVar = this.b;
            if (scbVar != null) {
                scbVar.e(true, false);
            }
            rh2 rh2Var2 = this.a;
            if (rh2Var2 != null) {
                rh2Var2.f();
            }
            ArrayList D0 = D0();
            ArrayList arrayList6 = new ArrayList();
            ip1 ip1Var = new ip1((Object) this, (Object) D0, (Object) arrayList6, (byte) 21);
            AtomicInteger atomicInteger = new AtomicInteger(0);
            for (int i5 = 0; i5 < D0.size(); i5++) {
                arrayList6.add(null);
                getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest((TLMethod) D0.get(i5), new vv0((Object) arrayList6, i5, (Object) atomicInteger, (Object) D0, (Object) ip1Var, (byte) 3)), this.classGuid);
            }
            return;
        }
        this.T = false;
        arrayList3.clear();
        arrayList.clear();
        arrayList2.clear();
        sp6Var3.b();
        sp6Var2.b();
        sp6Var.b();
        if (i2 == 1) {
            dxb dxbVar2 = this.r;
            if (dxbVar2 != null && (tybVar = dxbVar2.participants) != null) {
                int size3 = tybVar.participants.size();
                while (i < size3) {
                    TLRPC.ChatParticipant chatParticipant = this.r.participants.participants.get(i);
                    if ((chatParticipant instanceof TLRPC.TL_chatParticipantCreator) || (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                        arrayList3.add(chatParticipant);
                    }
                    sp6Var3.k(chatParticipant.user_id, chatParticipant);
                    i++;
                }
            }
        } else if (i2 == 2 && (dxbVar = this.r) != null && dxbVar.participants != null) {
            long j = getUserConfig().n;
            int size4 = this.r.participants.participants.size();
            while (i < size4) {
                TLRPC.ChatParticipant chatParticipant2 = this.r.participants.participants.get(i);
                int i6 = this.h1;
                if (i6 == 0 || chatParticipant2.user_id != j) {
                    if (i6 == 1) {
                        if (getContactsController().x(chatParticipant2.user_id)) {
                            arrayList2.add(chatParticipant2);
                            sp6Var2.k(chatParticipant2.user_id, chatParticipant2);
                        } else if (!faf.z(getMessagesController().b2(Long.valueOf(chatParticipant2.user_id)))) {
                            arrayList3.add(chatParticipant2);
                            sp6Var3.k(chatParticipant2.user_id, chatParticipant2);
                        }
                    } else if (getContactsController().x(chatParticipant2.user_id)) {
                        arrayList2.add(chatParticipant2);
                        sp6Var2.k(chatParticipant2.user_id, chatParticipant2);
                    } else {
                        k2d b2 = getMessagesController().b2(Long.valueOf(chatParticipant2.user_id));
                        if (b2 == null || !b2.bot) {
                            arrayList3.add(chatParticipant2);
                            sp6Var3.k(chatParticipant2.user_id, chatParticipant2);
                        } else {
                            arrayList.add(chatParticipant2);
                            sp6Var.k(chatParticipant2.user_id, chatParticipant2);
                        }
                    }
                }
                i++;
            }
        }
        rh2 rh2Var3 = this.a;
        if (rh2Var3 != null) {
            rh2Var3.f();
        }
        N0();
        rh2 rh2Var4 = this.a;
        if (rh2Var4 != null) {
            rh2Var4.f();
        }
    }

    public final ArrayList D0() {
        bxb bxbVar;
        utd utdVar = new utd();
        ArrayList arrayList = new ArrayList();
        arrayList.add(utdVar);
        utdVar.channel = getMessagesController().j1(this.Q);
        int i = this.R;
        if (i == 0) {
            utdVar.filter = new wwb((byte) 2);
        } else if (i == 1) {
            utdVar.filter = new wwb((byte) 0);
        } else if (i == 2) {
            dxb dxbVar = this.r;
            if (dxbVar == null || dxbVar.participants_count > 200 || (bxbVar = this.n) == null || !bxbVar.megagroup) {
                boolean z = this.M;
                if (this.h1 == 1) {
                    if (z) {
                        utdVar.filter = new wwb((byte) 3);
                    } else {
                        this.n1 = 2;
                        utdVar.filter = new ywb();
                        this.M = true;
                        arrayList.addAll(D0());
                    }
                } else if (!z) {
                    this.n1 = 3;
                    utdVar.filter = new ywb();
                    this.M = true;
                    arrayList.addAll(D0());
                } else if (this.L) {
                    utdVar.filter = new wwb((byte) 3);
                } else {
                    utdVar.filter = new xwb();
                    this.L = true;
                    arrayList.addAll(D0());
                }
            } else {
                utdVar.filter = new wwb((byte) 3);
            }
        } else if (i == 3) {
            utdVar.filter = new wwb((byte) 1);
        }
        utdVar.filter.q = "";
        utdVar.offset = 0;
        utdVar.limit = ex7.d3;
        return arrayList;
    }

    public final void E0(k2d k2dVar) {
        sp6 sp6Var;
        ArrayList arrayList;
        boolean z;
        UndoView undoView = this.h;
        long j = -this.Q;
        boolean z2 = this.s;
        undoView.m(j, k2dVar, z2 ? 9 : 10);
        this.n.creator = false;
        int i = 0;
        boolean z3 = false;
        while (true) {
            sp6Var = this.N;
            arrayList = this.I;
            if (i >= 3) {
                break;
            }
            boolean z4 = true;
            if (i == 0) {
                sp6Var = this.P;
                arrayList = this.K;
            } else if (i == 1) {
                sp6Var = this.O;
                arrayList = this.J;
            }
            TLObject tLObject = (TLObject) sp6Var.f(k2dVar.id);
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator = new TLRPC.TL_channelParticipantCreator();
                llc llcVar = new llc();
                tL_channelParticipantCreator.peer = llcVar;
                long j2 = k2dVar.id;
                llcVar.user_id = j2;
                sp6Var.k(j2, tL_channelParticipantCreator);
                int indexOf = arrayList.indexOf(tLObject);
                if (indexOf >= 0) {
                    arrayList.set(indexOf, tL_channelParticipantCreator);
                }
                z3 = true;
                z = true;
            } else {
                z = false;
            }
            long e = getUserConfig().e();
            TLObject tLObject2 = (TLObject) sp6Var.f(e);
            if (tLObject2 instanceof TLRPC.ChannelParticipant) {
                TLRPC.TL_channelParticipantAdmin tL_channelParticipantAdmin = new TLRPC.TL_channelParticipantAdmin();
                llc llcVar2 = new llc();
                tL_channelParticipantAdmin.peer = llcVar2;
                llcVar2.user_id = e;
                tL_channelParticipantAdmin.self = true;
                tL_channelParticipantAdmin.inviter_id = e;
                tL_channelParticipantAdmin.promoted_by = e;
                tL_channelParticipantAdmin.date = (int) (System.currentTimeMillis() / 1000);
                TLRPC.TL_chatAdminRights tL_chatAdminRights = new TLRPC.TL_chatAdminRights();
                tL_channelParticipantAdmin.admin_rights = tL_chatAdminRights;
                tL_chatAdminRights.add_admins = true;
                tL_chatAdminRights.manage_ranks = true;
                tL_chatAdminRights.pin_messages = true;
                tL_chatAdminRights.manage_topics = true;
                tL_chatAdminRights.invite_users = true;
                tL_chatAdminRights.ban_users = true;
                tL_chatAdminRights.delete_messages = true;
                tL_chatAdminRights.edit_messages = true;
                tL_chatAdminRights.post_messages = true;
                tL_chatAdminRights.change_info = true;
                if (!z2) {
                    tL_chatAdminRights.manage_call = true;
                }
                sp6Var.k(e, tL_channelParticipantAdmin);
                int indexOf2 = arrayList.indexOf(tLObject2);
                if (indexOf2 >= 0) {
                    arrayList.set(indexOf2, tL_channelParticipantAdmin);
                }
            } else {
                z4 = z;
            }
            if (z4) {
                Collections.sort(arrayList, new ua((byte) 27));
            }
            i++;
        }
        if (!z3) {
            TLRPC.TL_channelParticipantCreator tL_channelParticipantCreator2 = new TLRPC.TL_channelParticipantCreator();
            llc llcVar3 = new llc();
            tL_channelParticipantCreator2.peer = llcVar3;
            long j3 = k2dVar.id;
            llcVar3.user_id = j3;
            sp6Var.k(j3, tL_channelParticipantCreator2);
            arrayList.add(tL_channelParticipantCreator2);
            Collections.sort(arrayList, new ua((byte) 26));
            N0();
        }
        this.a.f();
        oh2 oh2Var = this.p1;
        if (oh2Var != null) {
            oh2Var.a(k2dVar);
        }
    }

    public final void F0(long j, TLObject tLObject, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights, String str, boolean z, int i, boolean z2) {
        mf2 mf2Var = new mf2(j, this.Q, tL_chatAdminRights, this.H, tL_chatBannedRights, str, i, z, tLObject == null, null);
        mf2Var.b1 = new gh2(this, tLObject, j, z2);
        presentFragment(mf2Var, z2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0165, code lost:
    
        if ((r15 && r6.z1) != r6.x1) goto L68;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G0() {
        vh2 vh2Var;
        dxb dxbVar;
        byte b = 0;
        int i = this.R;
        byte b2 = 3;
        if (i == 3) {
            bxb bxbVar = this.n;
            if (bxbVar.creator && !qe2.T(bxbVar) && ((this.s1 != this.t1 || this.B1) && this.r != null)) {
                mk7.w1(this.currentAccount).R(getParentActivity(), this.Q, this, new yg2(this, b), null);
                return;
            }
            vh2Var = this;
            if (!qe2.D(vh2Var.H).equals(vh2Var.y)) {
                vh2Var.getMessagesController().Z4(vh2Var.Q, vh2Var.H, qe2.T(vh2Var.n), vh2Var);
                bxb O0 = vh2Var.getMessagesController().O0(Long.valueOf(vh2Var.Q));
                if (O0 != null) {
                    O0.default_banned_rights = vh2Var.H;
                }
            }
            int i2 = vh2Var.s1;
            if (i2 != vh2Var.t1 && (dxbVar = vh2Var.r) != null) {
                dxbVar.slowmode_seconds = v0(i2);
                vh2Var.r.flags |= 131072;
                mk7 messagesController = vh2Var.getMessagesController();
                long j = vh2Var.Q;
                int i3 = vh2Var.r.slowmode_seconds;
                messagesController.getClass();
                tud tudVar = new tud();
                tudVar.seconds = i3;
                tudVar.channel = messagesController.j1(j);
                messagesController.getConnectionsManager().sendRequest(tudVar, new pe7(messagesController, j, (byte) 14));
            }
            boolean z = vh2Var.B1;
            if (z != vh2Var.A1 || (z && vh2Var.C1 != vh2Var.D1)) {
                yud yudVar = new yud();
                yudVar.channel = vh2Var.getMessagesController().j1(vh2Var.Q);
                yudVar.send_paid_messages_stars = vh2Var.B1 ? vh2Var.D1 : 0L;
                vh2Var.getConnectionsManager().sendRequest(yudVar, new bg1(b2));
                bxb O02 = vh2Var.getMessagesController().O0(Long.valueOf(vh2Var.Q));
                if (O02 != null) {
                    boolean z2 = vh2Var.B1;
                    int i4 = O02.flags2;
                    if (z2) {
                        O02.flags2 = i4 | TLObject.FLAG_14;
                        O02.send_paid_messages_stars = vh2Var.D1;
                    } else {
                        O02.flags2 = i4 & (-16385);
                        O02.send_paid_messages_stars = 0L;
                    }
                    vh2Var.getMessagesController().f4(O02, true);
                }
            }
            if (vh2Var.x0()) {
                boolean z3 = vh2Var.u1 && vh2Var.z0();
                int i5 = vh2Var.v1;
                if (z3) {
                    if (i5 == 0) {
                        vh2Var.getMessagesController().V4(1, vh2Var.Q);
                    }
                    vh2Var.getMessagesController().V4(vh2Var.v1, vh2Var.Q);
                } else {
                    if (i5 != 0) {
                        vh2Var.getMessagesController().V4(0, vh2Var.Q);
                    }
                    vh2Var.getMessagesController().V4(vh2Var.v1, vh2Var.Q);
                }
            }
        } else {
            vh2Var = this;
            if (i == 1) {
                boolean z4 = vh2Var.y1;
                if (z4 == vh2Var.w1) {
                }
                mk7 messagesController2 = vh2Var.getMessagesController();
                long j2 = vh2Var.Q;
                boolean z5 = vh2Var.y1;
                boolean z6 = z5 && vh2Var.z1;
                bxb O03 = messagesController2.O0(Long.valueOf(j2));
                if (O03 != null) {
                    O03.signatures = z5;
                    O03.signature_profiles = z6;
                    messagesController2.f4(O03, true);
                }
                sud sudVar = new sud();
                sudVar.channel = messagesController2.j1(j2);
                sudVar.signatures_enabled = z5;
                sudVar.profiles_enabled = z6;
                messagesController2.getConnectionsManager().sendRequest(sudVar, new re7(messagesController2, (byte) 13), 64);
                messagesController2.getNotificationCenter().k(ex7.K3, Long.valueOf(-j2));
            }
        }
        vh2Var.finishFragment();
    }

    public final void H0(long j) {
        sp6 sp6Var;
        ArrayList arrayList;
        dxb dxbVar;
        ph2 I0 = I0();
        boolean z = false;
        for (int i = 0; i < 3; i++) {
            if (i == 0) {
                sp6Var = this.P;
                arrayList = this.K;
            } else if (i == 1) {
                sp6Var = this.O;
                arrayList = this.J;
            } else {
                sp6Var = this.N;
                arrayList = this.I;
            }
            TLObject tLObject = (TLObject) sp6Var.f(j);
            if (tLObject != null) {
                sp6Var.l(j);
                arrayList.remove(tLObject);
                if (this.R == 0 && (dxbVar = this.r) != null) {
                    dxbVar.kicked_count--;
                }
                z = true;
            }
        }
        if (z) {
            L0(I0);
        }
        gh9 adapter = this.c.getAdapter();
        uh2 uh2Var = this.e;
        if (adapter == uh2Var) {
            q5a q5aVar = uh2Var.h;
            Object f = q5aVar.f.f(j);
            if (f != null) {
                q5aVar.e.remove(f);
            }
            Object f2 = q5aVar.h.f(j);
            if (f2 != null) {
                q5aVar.g.remove(f2);
            }
            Object f3 = uh2Var.e.f(j);
            if (f3 != null) {
                uh2Var.d.remove(f3);
            }
            uh2Var.f();
        }
    }

    public final ph2 I0() {
        ph2 ph2Var = new ph2(this);
        ph2Var.a = this.g1;
        ph2Var.h = this.a1;
        ph2Var.i = this.b1;
        ph2Var.k.clear();
        ph2Var.k.addAll(this.J);
        ph2Var.g = this.Y0;
        ph2Var.f = this.X0;
        ph2Var.l.clear();
        ph2Var.l.addAll(this.K);
        ph2Var.d = this.H0;
        ph2Var.e = this.I0;
        ph2Var.j.clear();
        ph2Var.j.addAll(this.I);
        ph2Var.e(ph2Var.b);
        return ph2Var;
    }

    public final void J0(dxb dxbVar) {
        this.r = dxbVar;
        if (dxbVar != null) {
            int t0 = t0();
            this.t1 = t0;
            this.s1 = t0;
            int i = this.r.boosts_unrestrict;
            this.u1 = i > 0;
            this.v1 = i;
            bxb O0 = getMessagesController().O0(Long.valueOf(this.Q));
            long j = O0 == null ? 0L : O0.send_paid_messages_stars;
            boolean z = j > 0;
            this.B1 = z;
            this.A1 = z;
            if (j <= 0) {
                j = 10;
            }
            long k = Utilities.k(j, getMessagesController().r4.Z1.f(), 1L);
            this.D1 = k;
            this.C1 = k;
        }
    }

    public final void K0(int i) {
        if (this.isPaused || !this.E1) {
            return;
        }
        if (this.c.getAdapter() == this.a && this.U) {
            return;
        }
        View view = null;
        for (int i2 = 0; i2 < this.c.getChildCount(); i2++) {
            View childAt = this.c.getChildAt(i2);
            if (childAt instanceof lp4) {
                view = childAt;
            }
        }
        if (view != null) {
            this.c.removeView(view);
            i--;
        }
        this.c.getViewTreeObserver().addOnPreDrawListener(new z42(this, (lp4) view, i, (byte) 1));
    }

    public final void L0(ph2 ph2Var) {
        View view;
        if (this.a == null) {
            N0();
            return;
        }
        N0();
        ph2Var.e(ph2Var.c);
        p88.a(ph2Var, true).c(this.a);
        ov ovVar = this.c;
        if (ovVar == null || this.d == null || ovVar.getChildCount() <= 0) {
            return;
        }
        int i = 0;
        int i2 = -1;
        while (true) {
            if (i >= this.c.getChildCount()) {
                view = null;
                break;
            }
            i2 = RecyclerView.U(this.c.getChildAt(i));
            if (i2 != -1) {
                view = this.c.getChildAt(i);
                break;
            }
            i++;
        }
        if (view != null) {
            this.d.g1(i2, view.getTop() - this.c.getPaddingTop());
        }
    }

    public final void M0(TLRPC.ChannelParticipant channelParticipant, TLRPC.TL_chatAdminRights tL_chatAdminRights, TLRPC.TL_chatBannedRights tL_chatBannedRights) {
        int i = 0;
        while (i < 3) {
            TLObject tLObject = (TLObject) (i == 0 ? this.P : i == 1 ? this.O : this.N).f(dc7.G1(channelParticipant.peer));
            if (tLObject instanceof TLRPC.ChannelParticipant) {
                TLRPC.ChannelParticipant channelParticipant2 = (TLRPC.ChannelParticipant) tLObject;
                channelParticipant2.admin_rights = tL_chatAdminRights;
                channelParticipant2.banned_rights = tL_chatBannedRights;
                channelParticipant = channelParticipant2;
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x01b7, code lost:
    
        if (qe2.w(2, r1) != false) goto L63;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void N0() {
        boolean z;
        boolean z2;
        dxb dxbVar;
        boolean z3;
        dxb dxbVar2;
        boolean z4;
        dxb dxbVar3;
        bxb bxbVar;
        bxb O0 = getMessagesController().O0(Long.valueOf(this.Q));
        this.n = O0;
        if (O0 != null) {
            this.y0 = -1;
            this.A0 = -1;
            this.B0 = -1;
            this.C0 = -1;
            this.D0 = -1;
            this.M0 = -1;
            this.N0 = -1;
            this.O0 = -1;
            this.P0 = -1;
            this.F0 = -1;
            this.G0 = -1;
            this.H0 = -1;
            this.J0 = -1;
            this.K0 = -1;
            this.x0 = -1;
            this.w0 = -1;
            this.v0 = -1;
            this.I0 = -1;
            this.e1 = -1;
            this.k1 = -1;
            this.l1 = -1;
            this.m1 = -1;
            this.f1 = -1;
            this.V = -1;
            this.W = -1;
            this.X = -1;
            this.h0 = -1;
            this.g0 = -1;
            this.i0 = -1;
            this.k0 = -1;
            this.p0 = -1;
            this.o0 = -1;
            this.l0 = -1;
            this.m0 = -1;
            this.n0 = -1;
            this.j0 = -1;
            this.E0 = -1;
            this.W0 = -1;
            this.X0 = -1;
            this.Y0 = -1;
            this.Z0 = -1;
            this.a1 = -1;
            this.b1 = -1;
            this.c1 = -1;
            this.Q0 = -1;
            this.R0 = -1;
            this.S0 = -1;
            this.T0 = -1;
            this.U0 = -1;
            this.V0 = -1;
            this.d1 = -1;
            this.i1 = -1;
            this.j1 = -1;
            this.Y = -1;
            this.Z = -1;
            this.a0 = -1;
            this.b0 = -1;
            this.c0 = -1;
            this.d0 = -1;
            this.e0 = -1;
            this.f0 = -1;
            this.q0 = -1;
            this.r0 = -1;
            this.s0 = -1;
            this.t0 = -1;
            this.u0 = -1;
            this.g1 = 0;
            ArrayList arrayList = this.I;
            boolean z5 = this.w;
            int i = 1;
            int i2 = this.R;
            if (i2 == 3) {
                int i3 = this.g1;
                int i4 = i3 + 1;
                this.g1 = i4;
                this.V = i3;
                if (!z5) {
                    this.W = i4;
                    int i5 = i3 + 3;
                    this.g1 = i5;
                    this.X = i3 + 2;
                    if (this.o1) {
                        this.Y = i5;
                        this.Z = i3 + 4;
                        this.a0 = i3 + 5;
                        this.b0 = i3 + 6;
                        this.c0 = i3 + 7;
                        this.d0 = i3 + 8;
                        this.e0 = i3 + 9;
                        this.f0 = i3 + 10;
                        this.g0 = i3 + 11;
                        i5 = i3 + 13;
                        this.g1 = i5;
                        this.n0 = i3 + 12;
                    }
                    this.k0 = i5;
                    int i6 = i5 + 2;
                    this.l0 = i5 + 1;
                    i4 = i5 + 3;
                    this.g1 = i4;
                    this.m0 = i6;
                }
                int i7 = i4 + 1;
                this.g1 = i7;
                this.j0 = i4;
                if (z5) {
                    this.g1 = i4 + 2;
                    this.p0 = i7;
                } else if (this.x) {
                    this.g1 = i4 + 2;
                    this.o0 = i7;
                }
                if (qe2.T(this.n)) {
                    bxb bxbVar2 = this.n;
                    if (bxbVar2.creator && bxbVar2.megagroup && !bxbVar2.gigagroup && !z5) {
                        int i8 = bxbVar2.participants_count;
                        dxb dxbVar4 = this.r;
                        if (Math.max(i8, dxbVar4 != null ? dxbVar4.participants_count : 0) >= getMessagesController().V2 - 1000) {
                            int i9 = this.g1;
                            this.K0 = i9;
                            this.v0 = i9 + 1;
                            this.w0 = i9 + 2;
                            this.g1 = i9 + 4;
                            this.x0 = i9 + 3;
                        }
                    }
                }
                dxb dxbVar5 = this.r;
                if (dxbVar5 != null && dxbVar5.paid_messages_available && !z5 && qe2.w(2, this.n) && (qe2.T(this.n) || ((bxbVar = this.n) != null && bxbVar.creator))) {
                    if (this.K0 == -1) {
                        int i10 = this.g1;
                        this.g1 = i10 + 1;
                        this.K0 = i10;
                    }
                    int i11 = this.g1;
                    this.q0 = i11;
                    int i12 = i11 + 2;
                    this.g1 = i12;
                    this.r0 = i11 + 1;
                    if (this.B1) {
                        this.s0 = i12;
                        this.t0 = i11 + 3;
                        this.g1 = i11 + 5;
                        this.u0 = i11 + 4;
                    }
                }
                if (!z5) {
                    if (qe2.T(this.n) || !this.n.creator) {
                        bxb bxbVar3 = this.n;
                        if (bxbVar3.megagroup) {
                            if (!bxbVar3.gigagroup) {
                            }
                        }
                    }
                    if (this.K0 == -1) {
                        int i13 = this.g1;
                        this.g1 = i13 + 1;
                        this.K0 = i13;
                    }
                    int i14 = this.g1;
                    this.Q0 = i14;
                    this.R0 = i14 + 1;
                    this.g1 = i14 + 3;
                    this.S0 = i14 + 2;
                }
                if (z0() && !z5) {
                    if (this.K0 == -1) {
                        int i15 = this.g1;
                        this.g1 = i15 + 1;
                        this.K0 = i15;
                    }
                    int i16 = this.g1;
                    int i17 = i16 + 1;
                    this.g1 = i17;
                    this.T0 = i16;
                    if (this.u1) {
                        int i18 = i16 + 2;
                        this.g1 = i18;
                        this.V0 = i17;
                        i17 = i18;
                    }
                    this.g1 = i17 + 1;
                    this.U0 = i17;
                }
                if (qe2.T(this.n) && !z5) {
                    if (this.K0 == -1) {
                        int i19 = this.g1;
                        this.g1 = i19 + 1;
                        this.K0 = i19;
                    }
                    int i20 = this.g1;
                    this.g1 = i20 + 1;
                    this.E0 = i20;
                }
                if ((this.S0 == -1 && this.v0 == -1) || this.E0 != -1) {
                    int i21 = this.g1;
                    this.g1 = i21 + 1;
                    this.J0 = i21;
                }
                if (qe2.w(2, this.n) && !z5 && u0() > 1 && (qe2.T(this.n) || this.n.creator)) {
                    int i22 = this.g1;
                    this.g1 = i22 + 1;
                    this.C0 = i22;
                }
                if (this.T && !(z4 = this.U)) {
                    if (z4 || (dxbVar3 = this.r) == null || dxbVar3.banned_count <= 0) {
                        return;
                    }
                    int i23 = this.g1;
                    this.g1 = i23 + 1;
                    this.i1 = i23;
                    return;
                }
                if (!arrayList.isEmpty()) {
                    int i24 = this.g1;
                    this.H0 = i24;
                    int size = arrayList.size() + i24;
                    this.g1 = size;
                    this.I0 = size;
                }
                if (this.C0 == -1 && this.H0 == -1) {
                    return;
                }
                int i25 = this.g1;
                this.g1 = i25 + 1;
                this.F0 = i25;
                return;
            }
            if (i2 == 0) {
                if (qe2.w(2, this.n)) {
                    int i26 = this.g1;
                    this.g1 = i26 + 1;
                    this.C0 = i26;
                    if (!arrayList.isEmpty() || (this.T && !this.U && (dxbVar2 = this.r) != null && dxbVar2.kicked_count > 0)) {
                        int i27 = this.g1;
                        this.g1 = i27 + 1;
                        this.e1 = i27;
                    }
                }
                if (this.T && !(z3 = this.U)) {
                    if (z3) {
                        return;
                    }
                    int i28 = this.g1;
                    this.G0 = i28;
                    this.g1 = i28 + 2;
                    this.i1 = i28 + 1;
                    return;
                }
                if (!arrayList.isEmpty()) {
                    int i29 = this.g1;
                    int i30 = i29 + 1;
                    this.g1 = i30;
                    this.G0 = i29;
                    this.H0 = i30;
                    int size2 = arrayList.size() + i30;
                    this.g1 = size2;
                    this.I0 = size2;
                }
                if (this.H0 == -1) {
                    int i31 = this.g1;
                    this.g1 = i31 + 1;
                    this.f1 = i31;
                    return;
                }
                int i32 = this.e1;
                int i33 = this.g1;
                if (i32 == -1) {
                    this.g1 = i33 + 1;
                    this.e1 = i33;
                    return;
                } else {
                    this.g1 = i33 + 1;
                    this.F0 = i33;
                    return;
                }
            }
            if (i2 == 1) {
                boolean z6 = this.S;
                if (!z6 && qe2.T(this.n)) {
                    bxb bxbVar4 = this.n;
                    if (bxbVar4.megagroup && !bxbVar4.gigagroup && ((dxbVar = this.r) == null || dxbVar.participants_count <= 200 || (!this.s && dxbVar.can_set_stickers))) {
                        boolean N = qe2.N(bxbVar4);
                        int i34 = this.g1;
                        if (N) {
                            this.A0 = i34;
                            this.g1 = i34 + 2;
                            this.B0 = i34 + 1;
                        } else {
                            this.g1 = i34 + 1;
                            this.F0 = i34;
                        }
                    }
                }
                if (qe2.w(4, this.n)) {
                    int i35 = this.g1;
                    this.g1 = i35 + 1;
                    this.C0 = i35;
                }
                if (!this.T || (z2 = this.U)) {
                    if (!arrayList.isEmpty()) {
                        int i36 = this.g1;
                        this.H0 = i36;
                        int size3 = arrayList.size() + i36;
                        this.g1 = size3;
                        this.I0 = size3;
                    }
                    if (!z5) {
                        int i37 = this.g1;
                        this.g1 = i37 + 1;
                        this.e1 = i37;
                    }
                } else if (!z2) {
                    int i38 = this.g1;
                    this.g1 = i38 + 1;
                    this.i1 = i38;
                }
                if (z6 || !qe2.V(this.n) || !qe2.N(this.n) || z5) {
                    return;
                }
                int i39 = this.g1;
                int i40 = i39 + 1;
                this.g1 = i40;
                this.k1 = i39;
                if (!this.y1) {
                    this.g1 = i39 + 2;
                    this.m1 = i40;
                    return;
                } else {
                    this.l1 = i40;
                    this.g1 = i39 + 3;
                    this.m1 = i39 + 2;
                    return;
                }
            }
            if (i2 == 2) {
                if (qe2.T(this.n) && !qe2.V(this.n) && !this.q1) {
                    int i41 = this.g1;
                    this.M0 = i41;
                    this.g1 = i41 + 2;
                    this.N0 = i41 + 1;
                }
                int i42 = this.h1;
                if (i42 == 0 && qe2.w(3, this.n)) {
                    int i43 = this.g1;
                    this.g1 = i43 + 1;
                    this.C0 = i43;
                }
                if (i42 == 0 && qe2.y(3, this.n)) {
                    int i44 = this.g1;
                    this.g1 = i44 + 1;
                    this.D0 = i44;
                }
                if (this.T && !(z = this.U)) {
                    if (z) {
                        return;
                    }
                    if (i42 == 0) {
                        int i45 = this.g1;
                        this.g1 = i45 + 1;
                        this.j1 = i45;
                    }
                    int i46 = this.g1;
                    this.g1 = i46 + 1;
                    this.i1 = i46;
                    return;
                }
                ArrayList arrayList2 = this.K;
                if (!arrayList2.isEmpty()) {
                    int i47 = this.g1;
                    int i48 = i47 + 1;
                    this.g1 = i48;
                    this.W0 = i47;
                    this.X0 = i48;
                    int size4 = arrayList2.size() + i48;
                    this.g1 = size4;
                    this.Y0 = size4;
                    r1 = 1;
                }
                ArrayList arrayList3 = this.J;
                if (arrayList3.isEmpty()) {
                    i = r1;
                } else {
                    int i49 = this.g1;
                    int i50 = i49 + 1;
                    this.g1 = i50;
                    this.Z0 = i49;
                    this.a1 = i50;
                    int size5 = arrayList3.size() + i50;
                    this.g1 = size5;
                    this.b1 = size5;
                }
                if (!arrayList.isEmpty()) {
                    if (i != 0) {
                        int i51 = this.g1;
                        this.g1 = i51 + 1;
                        this.c1 = i51;
                    }
                    int i52 = this.g1;
                    this.H0 = i52;
                    int size6 = arrayList.size() + i52;
                    this.g1 = size6;
                    this.I0 = size6;
                }
                int i53 = this.g1;
                if (i53 != 0) {
                    this.g1 = i53 + 1;
                    this.e1 = i53;
                }
            }
        }
    }

    public final void O0() {
        int hiddenChildCount;
        View Z;
        try {
            if (this.c != null) {
                int v0 = yle.v0(null, yle.s6, false);
                int v02 = yle.v0(null, yle.h6, false);
                if (v0 == this.H1 && v02 == this.I1) {
                    return;
                }
                this.H1 = v0;
                this.I1 = v02;
                int i = 1;
                while (i < 4) {
                    if (i == 0) {
                        hiddenChildCount = this.c.getChildCount();
                    } else {
                        ov ovVar = this.c;
                        hiddenChildCount = i == 1 ? ovVar.getHiddenChildCount() : i == 2 ? ovVar.getCachedChildCount() : ovVar.getAttachedScrapChildCount();
                    }
                    for (int i2 = 0; i2 < hiddenChildCount; i2++) {
                        if (i == 0) {
                            Z = this.c.getChildAt(i2);
                        } else {
                            ov ovVar2 = this.c;
                            Z = i == 1 ? ovVar2.Z(i2) : i == 2 ? ovVar2.S(i2) : ovVar2.R(i2);
                        }
                        if (Z instanceof fr6) {
                            ((fr6) Z).updateColors();
                        }
                    }
                    i++;
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.p6));
        hashSet.add(Integer.valueOf(yle.o6));
        hashSet.add(Integer.valueOf(yle.g6));
        hashSet.add(Integer.valueOf(yle.qj));
        hashSet.add(Integer.valueOf(yle.pj));
        hashSet.add(Integer.valueOf(yle.oj));
        hashSet.add(Integer.valueOf(yle.t6));
        hashSet.add(Integer.valueOf(yle.C6));
        hashSet.add(Integer.valueOf(yle.Z6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.v6));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.c6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean canBeginSlide() {
        return p0(true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        setHasOwnBackground(true);
        byte b = 0;
        this.r1 = false;
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        int i = this.h1;
        int i2 = this.R;
        byte b2 = 3;
        if (i2 == 3) {
            this.simpleActionBar.setTitle(fj6.M0(2131752262, "ChannelPermissions"));
        } else if (i2 == 0) {
            this.simpleActionBar.setTitle(fj6.M0(2131752389, "ChannelBlacklist"));
        } else if (i2 == 1) {
            this.simpleActionBar.setTitle(fj6.M0(2131752454, null));
        } else if (i2 == 2) {
            if (i == 0) {
                gva gvaVar = this.simpleActionBar;
                if (this.s) {
                    gvaVar.setTitle(fj6.M0(2131752214, null));
                } else {
                    gvaVar.setTitle(fj6.M0(2131752308, "ChannelMembers"));
                }
            } else if (i == 1) {
                this.simpleActionBar.setTitle(fj6.M0(2131752471, "ChannelAddAdmin"));
            } else if (i == 2) {
                this.simpleActionBar.setTitle(fj6.M0(2131752388, "ChannelBlockUser"));
            } else if (i == 3) {
                this.simpleActionBar.setTitle(fj6.M0(2131752470, "ChannelAddException"));
            }
        }
        byte b3 = 29;
        this.simpleActionBar.setActionBarMenuOnItemClick(new s8(this, b3));
        if (i != 0 || i2 == 2 || i2 == 0 || i2 == 3) {
            this.e = new uh2(this, context);
            nva a = this.simpleActionBar.E().a(0, R.drawable.outline_header_search);
            a.O();
            a.H0 = new s30(this, (byte) 5);
            this.f = a;
            if (i2 == 0 && !this.U) {
                a.setVisibility(8);
            }
            nva nvaVar = this.f;
            if (i2 == 3) {
                nvaVar.setSearchFieldHint(fj6.M0(2131752232, "ChannelSearchException"));
            } else {
                nvaVar.setSearchFieldHint(fj6.M0(2131745365, "Search"));
            }
            if (!qe2.T(this.n) && !this.n.creator) {
                this.f.setVisibility(8);
            }
            if (i2 == 3) {
                this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
            }
        } else if (i2 == 1 && qe2.V(this.n) && qe2.N(this.n)) {
            this.simpleActionBar.D(1, fj6.M0(2131745475, null), null, null);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        lp4 lp4Var = new lp4(context, null);
        this.F1 = lp4Var;
        lp4Var.setViewType(6);
        lp4 lp4Var2 = this.F1;
        lp4Var2.x = false;
        lp4Var2.setUseHeaderOffset(false);
        lp4 lp4Var3 = this.F1;
        int i3 = yle.A8;
        int i4 = yle.c6;
        lp4Var3.e(i3, i4, i4);
        frameLayout2.addView(this.F1, euh.d(-1, -1.0f, 0, 12.0f, 30.0f, 12.0f, 0.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G1 = radialProgressView;
        frameLayout2.addView(radialProgressView, euh.e(-2, -2, 17));
        this.F1.setVisibility(8);
        this.G1.setVisibility(8);
        scb scbVar = new scb(context, frameLayout2, 1, null);
        this.b = scbVar;
        scbVar.d.setText(fj6.M0(2131747703, null));
        this.b.e.setText(fj6.M0(2131745336, null));
        this.b.setVisibility(8);
        this.b.setAnimateLayoutChange(true);
        this.b.e(true, false);
        this.b.addView(frameLayout2, 0);
        ov ovVar = new ov((byte) 13, context, (Object) this);
        this.c = ovVar;
        ovVar.z1();
        this.c.setSectionsDrawBackground(true);
        ov ovVar2 = this.c;
        jh2 jh2Var = new jh2(this, b);
        this.d = jh2Var;
        ovVar2.setLayoutManager(jh2Var);
        kh2 kh2Var = new kh2(this);
        kh2Var.n(420L);
        kh2Var.o(i63.h);
        kh2Var.C = false;
        kh2Var.m = false;
        this.c.setItemAnimator(kh2Var);
        ov ovVar3 = this.c;
        ovVar3.a2 = true;
        ovVar3.b2 = false;
        rh2 rh2Var = new rh2(this, context);
        this.a = rh2Var;
        ovVar3.setAdapter(rh2Var);
        this.c.setVerticalScrollbarPosition(fj6.a0 ? 1 : 2);
        frameLayout.addView(this.c, euh.c(-1.0f, -1));
        frameLayout.addView(this.b, euh.c(-1.0f, -1));
        this.c.setOnItemClickListener(new yg2(this, b2));
        this.c.setOnItemLongClickListener(new yg2(this, (byte) 4));
        if (this.f != null) {
            this.c.setOnScrollListener(new x(this, b3));
        }
        UndoView undoView = new UndoView(context);
        this.h = undoView;
        frameLayout.addView(undoView, euh.d(-1, -2.0f, 83, 8.0f, 0.0f, 8.0f, 8.0f));
        N0();
        this.c.setEmptyView(this.b);
        ov ovVar4 = this.c;
        ovVar4.a2 = false;
        ovVar4.b2 = false;
        if (this.q1) {
            this.f.H(false);
        }
        return this.fragmentView;
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        byte b = 0;
        if (i != ex7.V) {
            if (i == ex7.A1 && ((Long) objArr[0]).longValue() == (-this.Q)) {
                lr5 lr5Var = this.parentLayout;
                if (lr5Var == null || lr5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                    return;
                } else {
                    finishFragment();
                    return;
                }
            }
            return;
        }
        dxb dxbVar = (dxb) objArr[0];
        boolean booleanValue = ((Boolean) objArr[2]).booleanValue();
        if (dxbVar.id == this.Q) {
            if (booleanValue && qe2.T(this.n)) {
                return;
            }
            boolean z = this.r != null;
            this.r = dxbVar;
            if (!z) {
                int t0 = t0();
                this.t1 = t0;
                this.s1 = t0;
                int i3 = this.r.boosts_unrestrict;
                this.u1 = i3 > 0;
                this.v1 = i3;
                bxb O0 = getMessagesController().O0(Long.valueOf(this.Q));
                long j = O0 == null ? 0L : O0.send_paid_messages_stars;
                boolean z2 = j > 0;
                this.B1 = z2;
                this.A1 = z2;
                if (j <= 0) {
                    j = 10;
                }
                long k = Utilities.k(j, getMessagesController().r4.Z1.f(), 1L);
                this.D1 = k;
                this.C1 = k;
            }
            nm.h3(new wg2(this, b));
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ch9 getListViewForSimpleGlass() {
        return this.c;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        zb2 zb2Var = new zb2(this, (byte) 2);
        arrayList.add(new cne(this.c, 16, new Class[]{bm5.class, fr6.class, br6.class, sie.class, nke.class, xwa.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.X5));
        arrayList.add(new cne(this.c, 0, new Class[]{sie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.O6));
        arrayList.add(new cne(this.c, 0, new Class[]{sie.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, yle.P6));
        int i = yle.s6;
        arrayList.add(new cne(this.c, 0, new Class[]{fr6.class}, new String[]{"statusColor"}, (Drawable[]) null, zb2Var, i));
        arrayList.add(new cne(this.c, 0, new Class[]{fr6.class}, new String[]{"statusOnlineColor"}, (Drawable[]) null, zb2Var, yle.h6));
        arrayList.add(new cne(this.b.d, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.A6));
        arrayList.add(new cne(this.b.e, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean needDelayOpenAnimation() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onBackPressed(boolean z) {
        return p0(z);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyHidden() {
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        getNotificationCenter().b(this, ex7.V);
        getNotificationCenter().b(this, ex7.A1);
        C0();
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, ex7.V);
        getNotificationCenter().n(this, ex7.A1);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onPause() {
        super.onPause();
        UndoView undoView = this.h;
        if (undoView != null) {
            undoView.d(0, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        nm.a3(getParentActivity(), this.classGuid);
        rh2 rh2Var = this.a;
        if (rh2Var != null) {
            rh2Var.f();
        }
        scb scbVar = this.b;
        if (scbVar != null) {
            scbVar.requestLayout();
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            O0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z) {
            this.E1 = true;
            if (z2 || !this.q1) {
                return;
            }
            this.f.getSearchField().requestFocus();
            nm.J3(this.f.getSearchField());
            this.f.setVisibility(8);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0031, code lost:
    
        if ((r0 && r5.z1) == r5.x1) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean p0(boolean z) {
        byte b = 1;
        if (!this.S) {
            if (qe2.D(this.H).equals(this.y) && this.t1 == this.s1 && !x0() && (r0 = this.y1) == this.w1) {
            }
            if (z) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131743141, "UserRestrictionsApplyChanges");
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                if (this.s) {
                    zeVar.X = fj6.M0(2131752230, "ChannelSettingsChangedAlert");
                } else {
                    zeVar.X = fj6.M0(2131749043, "GroupSettingsChangedAlert");
                }
                alertDialog$Builder.j(fj6.M0(2131754169, "ApplyTheme"), new yg2(this, b));
                alertDialog$Builder.g(fj6.M0(2131747112, "PassportDiscard"), new yg2(this, (byte) 2));
                showDialog(zeVar);
            }
            return false;
        }
        return true;
    }

    public final boolean q0(TLObject tLObject, boolean z, View view) {
        int i;
        long j;
        String str;
        boolean z2;
        TLRPC.TL_chatAdminRights tL_chatAdminRights;
        int i2;
        final long j2;
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        long j3;
        String str2;
        final byte b;
        String str3;
        int i3;
        boolean z3;
        boolean z4;
        String str4;
        int i4;
        String str5;
        int i5;
        if (tLObject == null || (i = this.h1) != 0) {
            return false;
        }
        if (tLObject instanceof TLRPC.ChannelParticipant) {
            TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) tLObject;
            j3 = dc7.G1(channelParticipant.peer);
            z2 = channelParticipant.can_edit;
            TLRPC.TL_chatBannedRights tL_chatBannedRights2 = channelParticipant.banned_rights;
            tL_chatAdminRights = channelParticipant.admin_rights;
            i2 = channelParticipant.date;
            str2 = channelParticipant.rank;
            j = 0;
            tL_chatBannedRights = tL_chatBannedRights2;
        } else {
            if (!(tLObject instanceof TLRPC.ChatParticipant)) {
                j = 0;
                str = null;
                z2 = false;
                tL_chatAdminRights = null;
                i2 = 0;
                j2 = 0;
                tL_chatBannedRights = null;
                if (j2 == j && j2 != getUserConfig().e()) {
                    boolean z5 = this.s;
                    int i6 = this.R;
                    if (i6 != 2) {
                        String str6 = str;
                        TLRPC.TL_chatAdminRights tL_chatAdminRights2 = tL_chatAdminRights;
                        final byte b2 = 1;
                        h16 K = h16.K(this, view);
                        if (i6 == 3 && qe2.w(2, this.n)) {
                            String M0 = fj6.M0(2131752345, null);
                            sh7 sh7Var = new sh7((Object) this, j2, (Object) tL_chatBannedRights, (Object) str6, (Object) tLObject, (byte) 2);
                            final byte b3 = 0;
                            K.b(R.drawable.msg_permissions, M0, sh7Var, false);
                            K.b(R.drawable.msg_delete, fj6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) { // from class: xg2
                                public final /* synthetic */ vh2 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b4 = b3;
                                    vh2 vh2Var = this.b;
                                    long j4 = j2;
                                    switch (b4) {
                                        case 0:
                                            vh2Var.r0(j4);
                                            break;
                                        case 1:
                                            vh2 vh2Var2 = this.b;
                                            vh2Var2.r0(j4);
                                            vh2Var2.getMessagesController().k(vh2Var2.Q, vh2Var2.getMessagesController().b2(Long.valueOf(j4)), null, vh2Var2, false, null, null);
                                            break;
                                        case 2:
                                            vh2Var.r0(j4);
                                            break;
                                        default:
                                            vh2 vh2Var3 = this.b;
                                            vh2Var3.getMessagesController().i5(vh2Var3.Q, vh2Var3.getMessagesController().b2(Long.valueOf(j4)), new TLRPC.TL_chatAdminRights(), "", !vh2Var3.s, vh2Var3, false, false, null, null, null);
                                            vh2Var3.H0(j4);
                                            break;
                                    }
                                }
                            }, true);
                        } else if (i6 == 0 && qe2.w(2, this.n)) {
                            if (qe2.w(3, this.n) && j2 > j && !qe2.Y(this.n)) {
                                if (z5) {
                                    i3 = 2131752467;
                                    str3 = null;
                                } else {
                                    str3 = null;
                                    i3 = 2131752465;
                                }
                                K.b(R.drawable.msg_contact_add, fj6.M0(i3, str3), new Runnable(this) { // from class: xg2
                                    public final /* synthetic */ vh2 b;

                                    {
                                        this.b = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        vh2 vh2Var = this.b;
                                        long j4 = j2;
                                        switch (b4) {
                                            case 0:
                                                vh2Var.r0(j4);
                                                break;
                                            case 1:
                                                vh2 vh2Var2 = this.b;
                                                vh2Var2.r0(j4);
                                                vh2Var2.getMessagesController().k(vh2Var2.Q, vh2Var2.getMessagesController().b2(Long.valueOf(j4)), null, vh2Var2, false, null, null);
                                                break;
                                            case 2:
                                                vh2Var.r0(j4);
                                                break;
                                            default:
                                                vh2 vh2Var3 = this.b;
                                                vh2Var3.getMessagesController().i5(vh2Var3.Q, vh2Var3.getMessagesController().b2(Long.valueOf(j4)), new TLRPC.TL_chatAdminRights(), "", !vh2Var3.s, vh2Var3, false, false, null, null, null);
                                                vh2Var3.H0(j4);
                                                break;
                                        }
                                    }
                                }, false);
                            }
                            final byte b4 = 2;
                            K.b(R.drawable.msg_delete, fj6.M0(2131752353, "ChannelDeleteFromList"), new Runnable(this) { // from class: xg2
                                public final /* synthetic */ vh2 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b4;
                                    vh2 vh2Var = this.b;
                                    long j4 = j2;
                                    switch (b42) {
                                        case 0:
                                            vh2Var.r0(j4);
                                            break;
                                        case 1:
                                            vh2 vh2Var2 = this.b;
                                            vh2Var2.r0(j4);
                                            vh2Var2.getMessagesController().k(vh2Var2.Q, vh2Var2.getMessagesController().b2(Long.valueOf(j4)), null, vh2Var2, false, null, null);
                                            break;
                                        case 2:
                                            vh2Var.r0(j4);
                                            break;
                                        default:
                                            vh2 vh2Var3 = this.b;
                                            vh2Var3.getMessagesController().i5(vh2Var3.Q, vh2Var3.getMessagesController().b2(Long.valueOf(j4)), new TLRPC.TL_chatAdminRights(), "", !vh2Var3.s, vh2Var3, false, false, null, null, null);
                                            vh2Var3.H0(j4);
                                            break;
                                    }
                                }
                            }, true);
                        } else if (i6 == 1 && qe2.w(4, this.n) && z2) {
                            if (this.n.creator || !(tLObject instanceof TLRPC.TL_channelParticipantCreator)) {
                                b = 3;
                                K.b(R.drawable.msg_admins, fj6.M0(2131751227, "EditAdminRights"), new sh7((Object) this, j2, (Object) tL_chatAdminRights2, (Object) str6, (Object) tLObject, (byte) 3), false);
                            } else {
                                b = 3;
                            }
                            K.b(R.drawable.msg_remove, fj6.M0(2131752240, "ChannelRemoveUserAdmin"), new Runnable(this) { // from class: xg2
                                public final /* synthetic */ vh2 b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b42 = b;
                                    vh2 vh2Var = this.b;
                                    long j4 = j2;
                                    switch (b42) {
                                        case 0:
                                            vh2Var.r0(j4);
                                            break;
                                        case 1:
                                            vh2 vh2Var2 = this.b;
                                            vh2Var2.r0(j4);
                                            vh2Var2.getMessagesController().k(vh2Var2.Q, vh2Var2.getMessagesController().b2(Long.valueOf(j4)), null, vh2Var2, false, null, null);
                                            break;
                                        case 2:
                                            vh2Var.r0(j4);
                                            break;
                                        default:
                                            vh2 vh2Var3 = this.b;
                                            vh2Var3.getMessagesController().i5(vh2Var3.Q, vh2Var3.getMessagesController().b2(Long.valueOf(j4)), new TLRPC.TL_chatAdminRights(), "", !vh2Var3.s, vh2Var3, false, false, null, null, null);
                                            vh2Var3.H0(j4);
                                            break;
                                    }
                                }
                            }, true);
                        }
                        K.Z(this.c.c1(view, false));
                        K.j0 = ex7.T2;
                        boolean z6 = K.A() > 0;
                        if (z || !z6) {
                            return z6;
                        }
                        K.c0();
                        return true;
                    }
                    k2d b22 = getMessagesController().b2(Long.valueOf(j2));
                    boolean z7 = qe2.w(4, this.n) && ((tLObject instanceof TLRPC.TL_channelParticipant) || (tLObject instanceof TLRPC.TL_channelParticipantBanned) || (tLObject instanceof TLRPC.TL_chatParticipant) || z2);
                    boolean z8 = tLObject instanceof TLRPC.TL_channelParticipantAdmin;
                    boolean z9 = !(z8 || (tLObject instanceof TLRPC.TL_channelParticipantCreator) || (tLObject instanceof TLRPC.TL_chatParticipantCreator) || (tLObject instanceof TLRPC.TL_chatParticipantAdmin)) || z2;
                    boolean z10 = z8 || (tLObject instanceof TLRPC.TL_chatParticipantAdmin);
                    boolean z11 = qe2.w(2, this.n) && z9 && !z5 && qe2.T(this.n) && !this.n.gigagroup;
                    if (i == 0) {
                        z7 &= !faf.z(b22);
                    }
                    if (z7) {
                        z3 = z11;
                    } else {
                        z3 = z11;
                        if (!qe2.w(2, this.n) || !z9) {
                            z4 = false;
                            if (!z || !z4) {
                                return z4;
                            }
                            TLRPC.TL_chatBannedRights tL_chatBannedRights3 = tL_chatBannedRights;
                            int i7 = i2;
                            boolean z12 = z7;
                            TLRPC.TL_chatAdminRights tL_chatAdminRights3 = tL_chatAdminRights;
                            boolean z13 = z3;
                            boolean z14 = z10;
                            uf ufVar = new uf(this, j2, i7, tLObject, tL_chatAdminRights3, tL_chatBannedRights3, str, z9);
                            long j4 = j2;
                            h16 K2 = h16.K(this, view);
                            K2.Z(this.c.c1(view, false));
                            if (z14) {
                                i4 = 2131751227;
                                str4 = null;
                            } else {
                                str4 = null;
                                i4 = 2131745070;
                            }
                            K2.l(R.drawable.msg_admins, fj6.M0(i4, str4), new wa2(ufVar, (byte) 5), z12);
                            K2.l(R.drawable.msg_permissions, fj6.M0(2131752483, "ChangePermissions"), new qp1(this, tLObject, b22, ufVar, (byte) 10), z13);
                            boolean z15 = qe2.w(2, this.n) && z9;
                            if (z5) {
                                str5 = "ChannelRemoveUser";
                                i5 = 2131752241;
                            } else {
                                str5 = "KickFromGroup";
                                i5 = 2131748697;
                            }
                            K2.m(R.drawable.msg_remove, new og2((Object) this, (Object) b22, j4, (byte) 19), fj6.M0(i5, str5), z15, true);
                            K2.j0 = ex7.T2;
                            K2.c0();
                            return true;
                        }
                    }
                    z4 = true;
                    if (!z) {
                    }
                    return z4;
                }
            }
            TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) tLObject;
            j3 = chatParticipant.user_id;
            i2 = chatParticipant.date;
            z2 = qe2.w(4, this.n);
            str2 = "";
            j = 0;
            tL_chatBannedRights = null;
            tL_chatAdminRights = null;
        }
        str = str2;
        j2 = j3;
        return j2 == j ? false : false;
    }

    public final void r0(long j) {
        if (this.w) {
            qvd qvdVar = new qvd();
            qvdVar.participant = getMessagesController().n1(j);
            qvdVar.community = getMessagesController().j1(this.Q);
            qvdVar.unban = true;
            getConnectionsManager().sendRequestTyped(qvdVar, new lc((byte) 0), new ga2(this, (byte) 3));
            return;
        }
        ftd ftdVar = new ftd();
        ftdVar.participant = getMessagesController().n1(j);
        ftdVar.channel = getMessagesController().j1(this.Q);
        ftdVar.banned_rights = new TLRPC.TL_chatBannedRights();
        getConnectionsManager().sendRequest(ftdVar, new fg(this, (byte) 14));
    }

    public final int t0() {
        dxb dxbVar = this.r;
        if (dxbVar == null) {
            return 0;
        }
        int i = dxbVar.slowmode_seconds;
        if (i == 5) {
            return 1;
        }
        if (i == 10) {
            return 2;
        }
        if (i == 30) {
            return 3;
        }
        if (i == 60) {
            return 4;
        }
        if (i == 300) {
            return 5;
        }
        if (i == 900) {
            return 6;
        }
        return i == 3600 ? 7 : 0;
    }

    public final int u0() {
        ArrayList<TLRPC.ChatParticipant> arrayList;
        dxb dxbVar = this.r;
        if (dxbVar == null) {
            return 0;
        }
        int i = dxbVar.participants_count;
        tyb tybVar = dxbVar.participants;
        return (tybVar == null || (arrayList = tybVar.participants) == null) ? i : Math.max(i, arrayList.size());
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final boolean x0() {
        boolean z = this.u1 && z0();
        dxb dxbVar = this.r;
        if (dxbVar != null) {
            int i = dxbVar.boosts_unrestrict;
            int i2 = this.v1;
            if (i != i2 || (!z ? i2 != 0 : i2 == 0)) {
                return true;
            }
        }
        return false;
    }

    public final boolean y0(int i) {
        return i == this.Y || i == this.Z || i == this.a0 || i == this.b0 || i == this.c0 || i == this.d0 || i == this.n0 || i == this.e0 || i == this.f0 || i == this.g0;
    }

    public final boolean z0() {
        bxb bxbVar = this.n;
        if (!bxbVar.megagroup || bxbVar.gigagroup || !qe2.y(13, bxbVar)) {
            return false;
        }
        if (this.s1 > 0) {
            return true;
        }
        TLRPC.TL_chatBannedRights tL_chatBannedRights = this.H;
        return tL_chatBannedRights.send_plain || tL_chatBannedRights.send_media || tL_chatBannedRights.send_photos || tL_chatBannedRights.send_videos || tL_chatBannedRights.send_stickers || tL_chatBannedRights.send_audios || tL_chatBannedRights.send_docs || tL_chatBannedRights.send_voices || tL_chatBannedRights.send_roundvideos || tL_chatBannedRights.embed_links || tL_chatBannedRights.send_polls || tL_chatBannedRights.send_reactions;
    }
}
