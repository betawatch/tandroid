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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x16 extends vy0 {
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
    public x16(Context context, TLObject tLObject, String str, e eVar, ewb ewbVar) {
        super(1, ewbVar, context, false);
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
        m1a m1aVar;
        final boolean z4;
        boolean isEmpty;
        TLRPC.ChatInvite chatInvite2;
        boolean z5;
        String format;
        this.u0 = false;
        this.t0 = false;
        H(jwb.d6);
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
                imageView.setBackground(jwb.f0(jwb.w0(jwb.i6, this.H0), 1, -1));
                hxb.s(imageView, jwb.yj, ewbVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new tf5(this, (byte) 17));
                int M = am.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, b1f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                lf0 lf0Var = new lf0(context);
                lf0Var.setRoundRadius(am.M(45.0f));
                linearLayout.addView(lf0Var, b1f.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.k1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        zc0 zc0Var = new zc0(this.k1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.k1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        String str5 = chat2.title;
                        i2 = chat2.participants_count;
                        lf0Var.a.U(chat2, zc0Var, chatInvite4);
                        lf0Var.f();
                        str4 = str5;
                        i = 17;
                    } else {
                        zc0 zc0Var2 = new zc0((ewb) null);
                        i = 17;
                        zc0Var2.j(0L, this.k1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.k1;
                        String str6 = chatInvite5.title;
                        i2 = chatInvite5.participants_count;
                        lf0Var.n(vs5.i(gf4.x(chatInvite5.photo.sizes, 50, false, null, false), this.k1.photo), "50_50", zc0Var2, this.k1);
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
                        zc0 zc0Var3 = new zc0(this.l1);
                        str4 = this.l1.title;
                        TLRPC.ChatFull N0 = li7.s1(this.a).N0(this.l1.id);
                        String str7 = N0 != null ? N0.about : null;
                        i2 = Math.max(this.l1.participants_count, N0 != null ? N0.participants_count : 0);
                        TLRPC.Chat chat3 = this.l1;
                        lf0Var.a.U(chat3, zc0Var3, chat3);
                        lf0Var.f();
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
                kua kuaVar = new kua(context);
                kuaVar.setTypeface(am.o());
                kuaVar.setTextSize(20);
                int i3 = jwb.j5;
                hxb.W(kuaVar, i3, ewbVar);
                kuaVar.l(str4, false);
                kuaVar.setGravity(i);
                linearLayout.addView(kuaVar, b1f.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : 20));
                if (!z) {
                    m1aVar = jwb.f1;
                } else {
                    if (!z3) {
                        if (z2) {
                            kuaVar.i(new zo2(jwb.e1, jwb.i1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.k1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || ve2.V(chatInvite7.chat))) || (ve2.T(this.l1) && !this.l1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = jwb.r5;
                        hxb.X(textView, i4, ewbVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        textView.setText(z4 ? jh6.M0(2131752293, null).toLowerCase() : jh6.M0(2131748368, null).toLowerCase());
                        linearLayout.addView(textView, b1f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            hxb.X(textView2, i3, ewbVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, b1f.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.k1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, b1f.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), ewbVar);
                            this.n1 = radialProgressView;
                            int i5 = jwb.Di;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(am.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, b1f.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.m1 = textView3;
                            int M2 = am.M(24.0f);
                            int w0 = jwb.w0(i5, this.H0);
                            int i6 = jwb.Fi;
                            int w02 = jwb.w0(i6, this.H0);
                            pg0 i0 = jwb.i0(M2, M2, M2, M2, w0, w02, w02);
                            dxb M3 = hxb.M(i5);
                            dxb M4 = hxb.M(i6);
                            textView3.setBackground(i0);
                            hxb.j(textView3, i0, M3, M4, ewbVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(jh6.M0(z4 ? 2131745830 : 2131745826, null));
                            hxb.X(textView3, jwb.Hi, ewbVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(am.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: u16
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final x16 x16Var = x16.this;
                                    TLRPC.Chat chat5 = x16Var.l1;
                                    final byte b = 0;
                                    am.g3(new Runnable() { // from class: v16
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            x16 x16Var2 = x16Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!x16Var2.I) {
                                                        x16Var2.m1.setVisibility(4);
                                                        x16Var2.n1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    x16Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = x16Var.k1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                                        tL_messages_importChatInvite.hash = x16Var.i1;
                                        ConnectionsManager.getInstance(x16Var.a).sendRequest(tL_messages_importChatInvite, new qd7(x16Var, j, z7, tL_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        li7.s1(x16Var.a).k(chat5.id, djc.h(x16Var.a).f(), null, null, true, new Runnable() { // from class: v16
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                x16 x16Var2 = x16Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!x16Var2.I) {
                                                            x16Var2.m1.setVisibility(4);
                                                            x16Var2.n1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        x16Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new c61((byte) 8, x16Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, b1f.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(jh6.M0(z4 ? 2131745828 : 2131745824, null));
                            hxb.X(textView4, i4, ewbVar);
                            linearLayout.addView(textView4, b1f.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            z5 = false;
                        } else {
                            int min = Math.min(this.k1.participants.size(), 3);
                            rd0 rd0Var = new rd0(context, false);
                            rd0Var.setAvatarsTextSize(am.M(20.0f));
                            rd0Var.setSize(am.M(38.0f));
                            rd0Var.setCount(min);
                            rd0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                rd0Var.b(i7, djc.t0, this.k1.participants.get(i7));
                            }
                            rd0Var.a(false);
                            linearLayout.addView(rd0Var, b1f.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            hxb.X(textView5, jwb.r5, ewbVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = y0(textView5, this.k1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = jh6.a0("RequestToJoinMembersTwo", null, 2131745818, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1));
                                } else if (i2 == 3) {
                                    format = jh6.a0("RequestToJoinMembersThree", null, 2131745819, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), y0(textView5, this.k1, 2));
                                    z5 = false;
                                } else {
                                    int max = Math.max(i2 - min, 2);
                                    z5 = false;
                                    format = String.format(jh6.J0(max, "RequestToJoinMembersAll"), y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), Integer.valueOf(max));
                                }
                            }
                            textView5.setText(format);
                            linearLayout.addView(textView5, b1f.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.k1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (ve2.T(chatInvite8.chat) && !this.k1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int M5 = am.M(24.0f);
                        int i8 = jwb.Di;
                        int w03 = jwb.w0(i8, this.H0);
                        int i9 = jwb.Fi;
                        int w04 = jwb.w0(i9, this.H0);
                        pg0 i02 = jwb.i0(M5, M5, M5, M5, w03, w04, w04);
                        dxb M6 = hxb.M(i8);
                        dxb M7 = hxb.M(i9);
                        textView6.setBackground(i02);
                        hxb.j(textView6, i02, M6, M7, ewbVar);
                        n7f.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(jh6.M0(z5 ? 2131746320 : 2131746319, null));
                        ah4.w(textView6, jwb.Hi, ewbVar, 1, 14.0f);
                        linearLayout.addView(textView6, b1f.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new vz(this, j, b));
                        return;
                    }
                    m1aVar = jwb.g1;
                }
                kuaVar.i(m1aVar);
                TLRPC.ChatInvite chatInvite72 = this.k1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = jwb.r5;
                hxb.X(textView7, i42, ewbVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                textView7.setText(z4 ? jh6.M0(2131752293, null).toLowerCase() : jh6.M0(2131748368, null).toLowerCase());
                linearLayout.addView(textView7, b1f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
                if (!isEmpty) {
                }
                chatInvite2 = this.k1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, b1f.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), ewbVar);
                this.n1 = radialProgressView2;
                int i52 = jwb.Di;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(am.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, b1f.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.m1 = textView32;
                int M22 = am.M(24.0f);
                int w05 = jwb.w0(i52, this.H0);
                int i62 = jwb.Fi;
                int w022 = jwb.w0(i62, this.H0);
                pg0 i03 = jwb.i0(M22, M22, M22, M22, w05, w022, w022);
                dxb M32 = hxb.M(i52);
                dxb M42 = hxb.M(i62);
                textView32.setBackground(i03);
                hxb.j(textView32, i03, M32, M42, ewbVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(jh6.M0(z4 ? 2131745830 : 2131745826, null));
                hxb.X(textView32, jwb.Hi, ewbVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(am.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: u16
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final x16 x16Var = x16.this;
                        TLRPC.Chat chat5 = x16Var.l1;
                        final byte b2 = 0;
                        am.g3(new Runnable() { // from class: v16
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                x16 x16Var2 = x16Var;
                                switch (b22) {
                                    case 0:
                                        if (!x16Var2.I) {
                                            x16Var2.m1.setVisibility(4);
                                            x16Var2.n1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        x16Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = x16Var.k1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                            tL_messages_importChatInvite.hash = x16Var.i1;
                            ConnectionsManager.getInstance(x16Var.a).sendRequest(tL_messages_importChatInvite, new qd7(x16Var, j, z7, tL_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            li7.s1(x16Var.a).k(chat5.id, djc.h(x16Var.a).f(), null, null, true, new Runnable() { // from class: v16
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    x16 x16Var2 = x16Var;
                                    switch (b222) {
                                        case 0:
                                            if (!x16Var2.I) {
                                                x16Var2.m1.setVisibility(4);
                                                x16Var2.n1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            x16Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new c61((byte) 8, x16Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, b1f.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(jh6.M0(z4 ? 2131745828 : 2131745824, null));
                hxb.X(textView42, i42, ewbVar);
                linearLayout.addView(textView42, b1f.t(-1, -2, 48, 24, 17, 24, 15));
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
        imageView2.setBackground(jwb.f0(jwb.w0(jwb.i6, this.H0), 1, -1));
        hxb.s(imageView2, jwb.yj, ewbVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new tf5(this, (byte) 17));
        int M8 = am.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, b1f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        lf0 lf0Var2 = new lf0(context);
        lf0Var2.setRoundRadius(am.M(45.0f));
        linearLayout2.addView(lf0Var2, b1f.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.k1;
        if (chatInvite == null) {
        }
        kua kuaVar2 = new kua(context);
        kuaVar2.setTypeface(am.o());
        kuaVar2.setTextSize(20);
        int i32 = jwb.j5;
        hxb.W(kuaVar2, i32, ewbVar);
        kuaVar2.l(str4, false);
        kuaVar2.setGravity(i);
        linearLayout2.addView(kuaVar2, b1f.t(-2, -2, 49, 10, 10, 10, i2 <= 0 ? 0 : 20));
        if (!z) {
        }
        kuaVar2.i(m1aVar);
        TLRPC.ChatInvite chatInvite722 = this.k1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = jwb.r5;
        hxb.X(textView72, i422, ewbVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        textView72.setText(z4 ? jh6.M0(2131752293, null).toLowerCase() : jh6.M0(2131748368, null).toLowerCase());
        linearLayout2.addView(textView72, b1f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : 20));
        if (!isEmpty) {
        }
        chatInvite2 = this.k1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, b1f.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), ewbVar);
        this.n1 = radialProgressView22;
        int i522 = jwb.Di;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(am.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, b1f.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.m1 = textView322;
        int M222 = am.M(24.0f);
        int w052 = jwb.w0(i522, this.H0);
        int i622 = jwb.Fi;
        int w0222 = jwb.w0(i622, this.H0);
        pg0 i032 = jwb.i0(M222, M222, M222, M222, w052, w0222, w0222);
        dxb M322 = hxb.M(i522);
        dxb M422 = hxb.M(i622);
        textView322.setBackground(i032);
        hxb.j(textView322, i032, M322, M422, ewbVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(jh6.M0(z4 ? 2131745830 : 2131745826, null));
        hxb.X(textView322, jwb.Hi, ewbVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(am.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: u16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final x16 x16Var = x16.this;
                TLRPC.Chat chat52 = x16Var.l1;
                final byte b2 = 0;
                am.g3(new Runnable() { // from class: v16
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        x16 x16Var2 = x16Var;
                        switch (b222) {
                            case 0:
                                if (!x16Var2.I) {
                                    x16Var2.m1.setVisibility(4);
                                    x16Var2.n1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                x16Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = x16Var.k1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                    tL_messages_importChatInvite.hash = x16Var.i1;
                    ConnectionsManager.getInstance(x16Var.a).sendRequest(tL_messages_importChatInvite, new qd7(x16Var, j, z7, tL_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    li7.s1(x16Var.a).k(chat52.id, djc.h(x16Var.a).f(), null, null, true, new Runnable() { // from class: v16
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            x16 x16Var2 = x16Var;
                            switch (b222) {
                                case 0:
                                    if (!x16Var2.I) {
                                        x16Var2.m1.setVisibility(4);
                                        x16Var2.n1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    x16Var2.dismiss();
                                    break;
                            }
                        }
                    }, new c61((byte) 8, x16Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, b1f.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(jh6.M0(z4 ? 2131745828 : 2131745824, null));
        hxb.X(textView422, i422, ewbVar);
        linearLayout2.addView(textView422, b1f.t(-1, -2, 48, 24, 17, 24, 15));
    }

    public static CharSequence y0(TextView textView, TLRPC.ChatInvite chatInvite, int i) {
        String str = chatInvite.participants.get(i).first_name;
        if (str == null) {
            str = "";
        }
        return TextUtils.ellipsize(str.trim(), textView.getPaint(), am.M(120.0f), TextUtils.TruncateAt.END);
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
        b41Var.b.setText(jh6.M0(2131745817, null));
        b41Var.c.setText(z ? jh6.M0(2131745827, null) : jh6.M0(2131745823, null));
        m41Var.b(b41Var, 2750).j();
    }

    @Override // vy0
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.F0 != this.h1 || (w0 = jwb.w0(jwb.d6, this.H0)) == this.F0) {
                return;
            }
            G(w0);
            this.h1 = this.F0;
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
