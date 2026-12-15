// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w26 extends vy0 {
    public static final /* synthetic */ int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public m41 o1;

    /* JADX WARN: Removed duplicated region for block: B:101:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0515  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w26(Context context, TLObject tLObject, String str, e eVar, ayb aybVar) {
        super(1, aybVar, context, false);
        String str2;
        final long j;
        long j2;
        TLRPC.ChatInvite chatInvite;
        int i;
        boolean z;
        boolean z2;
        boolean z3;
        int i2;
        String str3;
        String str4;
        w2a w2aVar;
        final boolean z4;
        boolean isEmpty;
        TLRPC.ChatInvite chatInvite2;
        boolean z5;
        String format;
        this.u0 = false;
        this.t0 = false;
        I(eyb.X5);
        this.h1 = this.F0;
        this.j1 = eVar;
        if (tLObject instanceof TLRPC.ChatInvite) {
            TLRPC.ChatInvite chatInvite3 = (TLRPC.ChatInvite) tLObject;
            this.k1 = chatInvite3;
            TLRPC.Chat chat = chatInvite3.chat;
            j2 = chat != null ? -chat.id : 0L;
        } else {
            if (!(tLObject instanceof TLRPC.Chat)) {
                str2 = str;
                j = 0;
                this.i1 = str2;
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                linearLayout.setClickable(true);
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.addView(linearLayout);
                NestedScrollView nestedScrollView = new NestedScrollView(context);
                nestedScrollView.addView(frameLayout);
                this.N = nestedScrollView;
                ImageView imageView = new ImageView(context);
                imageView.setBackground(eyb.c0(eyb.u0(eyb.c6, this.H0), 1, -1));
                gzb.s(imageView, eyb.sj, aybVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new rg5(this, (byte) 17));
                int M = bm.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, j3f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                mf0 mf0Var = new mf0(context);
                mf0Var.setRoundRadius(bm.M(45.0f));
                linearLayout.addView(mf0Var, j3f.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.k1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        ad0 ad0Var = new ad0(this.k1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.k1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        String str5 = chat2.title;
                        i2 = chat2.participants_count;
                        mf0Var.a.U(chat2, ad0Var, chatInvite4);
                        mf0Var.f();
                        str4 = str5;
                        i = 17;
                    } else {
                        ad0 ad0Var2 = new ad0((ayb) null);
                        i = 17;
                        ad0Var2.j(0L, this.k1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.k1;
                        String str6 = chatInvite5.title;
                        i2 = chatInvite5.participants_count;
                        mf0Var.n(tt5.i(xf4.x(chatInvite5.photo.sizes, 50, false, null, false), this.k1.photo), "50_50", ad0Var2, this.k1);
                        str4 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.k1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                } else {
                    i = 17;
                    if (this.l1 != null) {
                        ad0 ad0Var3 = new ad0(this.l1);
                        str4 = this.l1.title;
                        TLRPC.ChatFull N0 = mj7.s1(this.a).N0(this.l1.id);
                        String str7 = N0 != null ? N0.about : null;
                        i2 = Math.max(this.l1.participants_count, N0 != null ? N0.participants_count : 0);
                        TLRPC.Chat chat3 = this.l1;
                        mf0Var.a.U(chat3, ad0Var3, chat3);
                        mf0Var.f();
                        TLRPC.Chat chat4 = this.l1;
                        z2 = chat4.verified;
                        boolean z6 = chat4.fake;
                        z = chat4.scam;
                        String str8 = str7;
                        z3 = z6;
                        str3 = str8;
                    } else {
                        z = false;
                        z2 = false;
                        z3 = false;
                        i2 = 0;
                        str3 = null;
                        str4 = null;
                    }
                }
                wva wvaVar = new wva(context);
                wvaVar.setTypeface(bm.o());
                wvaVar.setTextSize(20);
                int i3 = eyb.d5;
                gzb.W(wvaVar, i3, aybVar);
                wvaVar.l(str4, false);
                wvaVar.setGravity(i);
                linearLayout.addView(wvaVar, j3f.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : 20));
                if (!z) {
                    w2aVar = eyb.d1;
                } else {
                    if (!z3) {
                        if (z2) {
                            wvaVar.i(new lp2(eyb.c1, eyb.g1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.k1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || bf2.V(chatInvite7.chat))) || (bf2.T(this.l1) && !this.l1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = eyb.l5;
                        gzb.X(textView, i4, aybVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        textView.setText(z4 ? ii6.M0(2131752293, null).toLowerCase() : ii6.M0(2131748359, null).toLowerCase());
                        linearLayout.addView(textView, j3f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            gzb.X(textView2, i3, aybVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, j3f.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.k1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, j3f.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), aybVar);
                            this.n1 = radialProgressView;
                            int i5 = eyb.xi;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(bm.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, j3f.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.m1 = textView3;
                            int M2 = bm.M(24.0f);
                            int u0 = eyb.u0(i5, this.H0);
                            int i6 = eyb.zi;
                            int u02 = eyb.u0(i6, this.H0);
                            xv9 g0 = eyb.g0(M2, M2, M2, M2, u0, u02, u02);
                            czb M3 = gzb.M(i5);
                            czb M4 = gzb.M(i6);
                            textView3.setBackground(g0);
                            gzb.j(textView3, g0, M3, M4, aybVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(ii6.M0(z4 ? 2131745814 : 2131745810, null));
                            gzb.X(textView3, eyb.Bi, aybVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(bm.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: t26
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final w26 w26Var = w26.this;
                                    TLRPC.Chat chat5 = w26Var.l1;
                                    final byte b = 0;
                                    bm.g3(new Runnable() { // from class: u26
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            w26 w26Var2 = w26Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!w26Var2.I) {
                                                        w26Var2.m1.setVisibility(4);
                                                        w26Var2.n1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    w26Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = w26Var.k1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                                        tL_messages_importChatInvite.hash = w26Var.i1;
                                        ConnectionsManager.getInstance(w26Var.a).sendRequest(tL_messages_importChatInvite, new re7(w26Var, j, z7, tL_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        mj7.s1(w26Var.a).k(chat5.id, glc.h(w26Var.a).f(), null, null, true, new Runnable() { // from class: u26
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                w26 w26Var2 = w26Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!w26Var2.I) {
                                                            w26Var2.m1.setVisibility(4);
                                                            w26Var2.n1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        w26Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new c61((byte) 8, w26Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, j3f.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(ii6.M0(z4 ? 2131745812 : 2131745808, null));
                            gzb.X(textView4, i4, aybVar);
                            linearLayout.addView(textView4, j3f.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            z5 = false;
                        } else {
                            int min = Math.min(this.k1.participants.size(), 3);
                            sd0 sd0Var = new sd0(context, false);
                            sd0Var.setAvatarsTextSize(bm.M(20.0f));
                            sd0Var.setSize(bm.M(38.0f));
                            sd0Var.setCount(min);
                            sd0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                sd0Var.b(i7, glc.t0, this.k1.participants.get(i7));
                            }
                            sd0Var.a(false);
                            linearLayout.addView(sd0Var, j3f.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            gzb.X(textView5, eyb.l5, aybVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = y0(textView5, this.k1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = ii6.a0("RequestToJoinMembersTwo", null, 2131745802, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1));
                                } else if (i2 == 3) {
                                    format = ii6.a0("RequestToJoinMembersThree", null, 2131745803, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), y0(textView5, this.k1, 2));
                                    z5 = false;
                                } else {
                                    int max = Math.max(i2 - min, 2);
                                    z5 = false;
                                    format = String.format(ii6.J0(max, "RequestToJoinMembersAll"), y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), Integer.valueOf(max));
                                }
                            }
                            textView5.setText(format);
                            linearLayout.addView(textView5, j3f.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.k1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (bf2.T(chatInvite8.chat) && !this.k1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int M5 = bm.M(24.0f);
                        int i8 = eyb.xi;
                        int u03 = eyb.u0(i8, this.H0);
                        int i9 = eyb.zi;
                        int u04 = eyb.u0(i9, this.H0);
                        xv9 g02 = eyb.g0(M5, M5, M5, M5, u03, u04, u04);
                        czb M6 = gzb.M(i8);
                        czb M7 = gzb.M(i9);
                        textView6.setBackground(g02);
                        gzb.j(textView6, g02, M6, M7, aybVar);
                        t9f.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(ii6.M0(z5 ? 2131746304 : 2131746303, null));
                        zu2.s(textView6, eyb.Bi, aybVar, 1, 14.0f);
                        linearLayout.addView(textView6, j3f.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new wz(this, j, b));
                        return;
                    }
                    w2aVar = eyb.e1;
                }
                wvaVar.i(w2aVar);
                TLRPC.ChatInvite chatInvite72 = this.k1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = eyb.l5;
                gzb.X(textView7, i42, aybVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                textView7.setText(z4 ? ii6.M0(2131752293, null).toLowerCase() : ii6.M0(2131748359, null).toLowerCase());
                linearLayout.addView(textView7, j3f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                if (!isEmpty) {
                }
                chatInvite2 = this.k1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, j3f.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), aybVar);
                this.n1 = radialProgressView2;
                int i52 = eyb.xi;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(bm.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, j3f.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.m1 = textView32;
                int M22 = bm.M(24.0f);
                int u05 = eyb.u0(i52, this.H0);
                int i62 = eyb.zi;
                int u022 = eyb.u0(i62, this.H0);
                xv9 g03 = eyb.g0(M22, M22, M22, M22, u05, u022, u022);
                czb M32 = gzb.M(i52);
                czb M42 = gzb.M(i62);
                textView32.setBackground(g03);
                gzb.j(textView32, g03, M32, M42, aybVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(ii6.M0(z4 ? 2131745814 : 2131745810, null));
                gzb.X(textView32, eyb.Bi, aybVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(bm.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: t26
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final w26 w26Var = w26.this;
                        TLRPC.Chat chat5 = w26Var.l1;
                        final byte b2 = 0;
                        bm.g3(new Runnable() { // from class: u26
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                w26 w26Var2 = w26Var;
                                switch (b22) {
                                    case 0:
                                        if (!w26Var2.I) {
                                            w26Var2.m1.setVisibility(4);
                                            w26Var2.n1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        w26Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = w26Var.k1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                            tL_messages_importChatInvite.hash = w26Var.i1;
                            ConnectionsManager.getInstance(w26Var.a).sendRequest(tL_messages_importChatInvite, new re7(w26Var, j, z7, tL_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            mj7.s1(w26Var.a).k(chat5.id, glc.h(w26Var.a).f(), null, null, true, new Runnable() { // from class: u26
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    w26 w26Var2 = w26Var;
                                    switch (b222) {
                                        case 0:
                                            if (!w26Var2.I) {
                                                w26Var2.m1.setVisibility(4);
                                                w26Var2.n1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            w26Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new c61((byte) 8, w26Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, j3f.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(ii6.M0(z4 ? 2131745812 : 2131745808, null));
                gzb.X(textView42, i42, aybVar);
                linearLayout.addView(textView42, j3f.t(-1, -2, 48, 24, 17, 24, 15));
            }
            TLRPC.Chat chat5 = (TLRPC.Chat) tLObject;
            this.l1 = chat5;
            j2 = chat5.id;
        }
        str2 = str;
        j = j2;
        this.i1 = str2;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setClickable(true);
        FrameLayout frameLayout3 = new FrameLayout(context);
        frameLayout3.addView(linearLayout2);
        NestedScrollView nestedScrollView2 = new NestedScrollView(context);
        nestedScrollView2.addView(frameLayout3);
        this.N = nestedScrollView2;
        ImageView imageView2 = new ImageView(context);
        imageView2.setBackground(eyb.c0(eyb.u0(eyb.c6, this.H0), 1, -1));
        gzb.s(imageView2, eyb.sj, aybVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new rg5(this, (byte) 17));
        int M8 = bm.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, j3f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        mf0 mf0Var2 = new mf0(context);
        mf0Var2.setRoundRadius(bm.M(45.0f));
        linearLayout2.addView(mf0Var2, j3f.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.k1;
        if (chatInvite == null) {
        }
        wva wvaVar2 = new wva(context);
        wvaVar2.setTypeface(bm.o());
        wvaVar2.setTextSize(20);
        int i32 = eyb.d5;
        gzb.W(wvaVar2, i32, aybVar);
        wvaVar2.l(str4, false);
        wvaVar2.setGravity(i);
        linearLayout2.addView(wvaVar2, j3f.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : 20));
        if (!z) {
        }
        wvaVar2.i(w2aVar);
        TLRPC.ChatInvite chatInvite722 = this.k1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = eyb.l5;
        gzb.X(textView72, i422, aybVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        textView72.setText(z4 ? ii6.M0(2131752293, null).toLowerCase() : ii6.M0(2131748359, null).toLowerCase());
        linearLayout2.addView(textView72, j3f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
        if (!isEmpty) {
        }
        chatInvite2 = this.k1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, j3f.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), aybVar);
        this.n1 = radialProgressView22;
        int i522 = eyb.xi;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(bm.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, j3f.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.m1 = textView322;
        int M222 = bm.M(24.0f);
        int u052 = eyb.u0(i522, this.H0);
        int i622 = eyb.zi;
        int u0222 = eyb.u0(i622, this.H0);
        xv9 g032 = eyb.g0(M222, M222, M222, M222, u052, u0222, u0222);
        czb M322 = gzb.M(i522);
        czb M422 = gzb.M(i622);
        textView322.setBackground(g032);
        gzb.j(textView322, g032, M322, M422, aybVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(ii6.M0(z4 ? 2131745814 : 2131745810, null));
        gzb.X(textView322, eyb.Bi, aybVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(bm.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: t26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final w26 w26Var = w26.this;
                TLRPC.Chat chat52 = w26Var.l1;
                final byte b2 = 0;
                bm.g3(new Runnable() { // from class: u26
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        w26 w26Var2 = w26Var;
                        switch (b222) {
                            case 0:
                                if (!w26Var2.I) {
                                    w26Var2.m1.setVisibility(4);
                                    w26Var2.n1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                w26Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = w26Var.k1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                    tL_messages_importChatInvite.hash = w26Var.i1;
                    ConnectionsManager.getInstance(w26Var.a).sendRequest(tL_messages_importChatInvite, new re7(w26Var, j, z7, tL_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    mj7.s1(w26Var.a).k(chat52.id, glc.h(w26Var.a).f(), null, null, true, new Runnable() { // from class: u26
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            w26 w26Var2 = w26Var;
                            switch (b222) {
                                case 0:
                                    if (!w26Var2.I) {
                                        w26Var2.m1.setVisibility(4);
                                        w26Var2.n1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    w26Var2.dismiss();
                                    break;
                            }
                        }
                    }, new c61((byte) 8, w26Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, j3f.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(ii6.M0(z4 ? 2131745812 : 2131745808, null));
        gzb.X(textView422, i422, aybVar);
        linearLayout2.addView(textView422, j3f.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), bm.M(120.0f), TextUtils.TruncateAt.END);
    }

    public static void z0(Context context, e eVar, m41 m41Var, boolean z) {
        if (context == null) {
            if (eVar != null) {
                eVar.getContext();
                return;
            }
            return;
        }
        if (m41Var == null) {
            m41Var = m41.b0(eVar);
        }
        b41 b41Var = new b41(context, eVar.getResourceProvider());
        b41Var.a.f(R.raw.timer_3, 28, 28, null);
        b41Var.b.setText(ii6.M0(2131745801, null));
        b41Var.c.setText(z ? ii6.M0(2131745811, null) : ii6.M0(2131745807, null));
        m41Var.b(b41Var, 2750).j();
    }

    @Override // vy0
    public final void l0() {
        int u0;
        super.l0();
        try {
            if (this.F0 != this.h1 || (u0 = eyb.u0(eyb.X5, this.H0)) == this.F0) {
                return;
            }
            H(u0);
            this.h1 = this.F0;
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
