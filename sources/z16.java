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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z16 extends vy0 {
    public static final /* synthetic */ int p1 = 0;
    public int h1;
    public final String i1;
    public final e j1;
    public final TLRPC.ChatInvite k1;
    public final TLRPC.Chat l1;
    public final TextView m1;
    public final RadialProgressView n1;
    public m41 o1;

    /* JADX WARN: Removed duplicated region for block: B:100:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0519  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x051e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z16(Context context, TLObject tLObject, String str, e eVar, iwb iwbVar) {
        super(1, iwbVar, context, false);
        String str2;
        final long j;
        long j2;
        TLRPC.ChatInvite chatInvite;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        String str3;
        String str4;
        v1a v1aVar;
        final boolean z4;
        boolean isEmpty;
        int i2;
        String lowerCase;
        TLRPC.ChatInvite chatInvite2;
        float f;
        boolean z5;
        String format;
        String str5;
        this.u0 = false;
        this.t0 = false;
        I(nwb.d6);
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
                imageView.setBackground(nwb.f0(nwb.w0(nwb.i6, this.H0), 1, -1));
                lxb.s(imageView, nwb.yj, iwbVar, PorterDuff.Mode.SRC_ATOP);
                imageView.setImageResource(R.drawable.ic_layer_close);
                imageView.setOnClickListener(new tf5(this, (byte) 16));
                int M = bm.M(8.0f);
                imageView.setPadding(M, M, M, M);
                frameLayout.addView(imageView, k1f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
                lf0 lf0Var = new lf0(context);
                lf0Var.setRoundRadius(bm.M(45.0f));
                linearLayout.addView(lf0Var, k1f.t(90, 90, 49, 0, 27, 0, 0));
                chatInvite = this.k1;
                if (chatInvite == null) {
                    if (chatInvite.chat != null) {
                        zc0 zc0Var = new zc0(this.k1.chat);
                        TLRPC.ChatInvite chatInvite4 = this.k1;
                        TLRPC.Chat chat2 = chatInvite4.chat;
                        str5 = chat2.title;
                        i = chat2.participants_count;
                        lf0Var.a.U(chat2, zc0Var, chatInvite4);
                        lf0Var.f();
                    } else {
                        zc0 zc0Var2 = new zc0((iwb) null);
                        zc0Var2.j(0L, this.k1.title, null, null);
                        TLRPC.ChatInvite chatInvite5 = this.k1;
                        String str6 = chatInvite5.title;
                        i = chatInvite5.participants_count;
                        lf0Var.n(ws5.i(hf4.x(chatInvite5.photo.sizes, 50, false, null, false), this.k1.photo), "50_50", zc0Var2, this.k1);
                        str5 = str6;
                    }
                    TLRPC.ChatInvite chatInvite6 = this.k1;
                    str3 = chatInvite6.about;
                    z2 = chatInvite6.verified;
                    z3 = chatInvite6.fake;
                    z = chatInvite6.scam;
                    str4 = str5;
                } else if (this.l1 != null) {
                    zc0 zc0Var3 = new zc0(this.l1);
                    String str7 = this.l1.title;
                    TLRPC.ChatFull N0 = xi7.s1(this.a).N0(this.l1.id);
                    String str8 = N0 != null ? N0.about : null;
                    i = Math.max(this.l1.participants_count, N0 != null ? N0.participants_count : 0);
                    TLRPC.Chat chat3 = this.l1;
                    lf0Var.a.U(chat3, zc0Var3, chat3);
                    lf0Var.f();
                    TLRPC.Chat chat4 = this.l1;
                    boolean z6 = chat4.verified;
                    z3 = chat4.fake;
                    z = chat4.scam;
                    z2 = z6;
                    str3 = str8;
                    str4 = str7;
                } else {
                    z = false;
                    z2 = false;
                    z3 = false;
                    i = 0;
                    str3 = null;
                    str4 = null;
                }
                qua quaVar = new qua(context);
                quaVar.setTypeface(bm.o());
                quaVar.setTextSize(20);
                int i3 = nwb.j5;
                lxb.W(quaVar, i3, iwbVar);
                quaVar.l(str4, false);
                quaVar.setGravity(17);
                linearLayout.addView(quaVar, k1f.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
                if (!z) {
                    v1aVar = nwb.f1;
                } else {
                    if (!z3) {
                        if (z2) {
                            quaVar.i(new zo2(nwb.e1, nwb.i1));
                        }
                        TLRPC.ChatInvite chatInvite7 = this.k1;
                        z4 = (chatInvite7 == null && ((chatInvite7.channel && !chatInvite7.megagroup) || we2.V(chatInvite7.chat))) || (we2.T(this.l1) && !this.l1.megagroup);
                        isEmpty = TextUtils.isEmpty(str3);
                        TextView textView = new TextView(context);
                        textView.setTextSize(1, 13.0f);
                        int i4 = nwb.r5;
                        lxb.X(textView, i4, iwbVar);
                        textView.setSingleLine(true);
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView.setEllipsize(truncateAt);
                        if (z4) {
                            lowerCase = kh6.M0(2131752292, null).toLowerCase();
                            i2 = 20;
                        } else {
                            i2 = 20;
                            lowerCase = kh6.M0(2131748376, null).toLowerCase();
                        }
                        textView.setText(lowerCase);
                        linearLayout.addView(textView, k1f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                        if (!isEmpty) {
                            TextView textView2 = new TextView(context);
                            textView2.setGravity(17);
                            textView2.setText(str3);
                            lxb.X(textView2, i3, iwbVar);
                            textView2.setTextSize(1, 15.0f);
                            linearLayout.addView(textView2, k1f.t(-1, -2, 48, 24, 10, 24, 20));
                        }
                        chatInvite2 = this.k1;
                        if (chatInvite2 != null || chatInvite2.request_needed) {
                            FrameLayout frameLayout2 = new FrameLayout(getContext());
                            linearLayout.addView(frameLayout2, k1f.o(-1, -2));
                            RadialProgressView radialProgressView = new RadialProgressView(getContext(), iwbVar);
                            this.n1 = radialProgressView;
                            int i5 = nwb.Di;
                            radialProgressView.setProgressColorKey(i5);
                            radialProgressView.setSize(bm.M(32.0f));
                            radialProgressView.setVisibility(4);
                            frameLayout2.addView(radialProgressView, k1f.e(48, 48, 17));
                            TextView textView3 = new TextView(getContext());
                            this.m1 = textView3;
                            int M2 = bm.M(24.0f);
                            int w0 = nwb.w0(i5, this.H0);
                            int i6 = nwb.Fi;
                            int w02 = nwb.w0(i6, this.H0);
                            pg0 i0 = nwb.i0(M2, M2, M2, M2, w0, w02, w02);
                            hxb M3 = lxb.M(i5);
                            hxb M4 = lxb.M(i6);
                            textView3.setBackground(i0);
                            lxb.j(textView3, i0, M3, M4, iwbVar);
                            textView3.setEllipsize(truncateAt);
                            textView3.setGravity(17);
                            textView3.setSingleLine(true);
                            textView3.setText(kh6.M0(z4 ? 2131745838 : 2131745834, null));
                            lxb.X(textView3, nwb.Hi, iwbVar);
                            textView3.setTextSize(1, 14.0f);
                            textView3.setTypeface(bm.o());
                            textView3.setOnClickListener(new View.OnClickListener() { // from class: w16
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    final z16 z16Var = z16.this;
                                    TLRPC.Chat chat5 = z16Var.l1;
                                    final byte b = 0;
                                    bm.g3(new Runnable() { // from class: x16
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b2 = b;
                                            z16 z16Var2 = z16Var;
                                            switch (b2) {
                                                case 0:
                                                    if (!z16Var2.I) {
                                                        z16Var2.m1.setVisibility(4);
                                                        z16Var2.n1.setVisibility(0);
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    z16Var2.dismiss();
                                                    break;
                                            }
                                        }
                                    }, 400L);
                                    TLRPC.ChatInvite chatInvite8 = z16Var.k1;
                                    boolean z7 = z4;
                                    if (chatInvite8 != null || chat5 == null) {
                                        TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                                        tL_messages_importChatInvite.hash = z16Var.i1;
                                        ConnectionsManager.getInstance(z16Var.a).sendRequest(tL_messages_importChatInvite, new ce7(z16Var, j, z7, tL_messages_importChatInvite), 2);
                                    } else {
                                        final byte b2 = 1;
                                        xi7.s1(z16Var.a).k(chat5.id, njc.h(z16Var.a).f(), null, null, true, new Runnable() { // from class: x16
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                byte b22 = b2;
                                                z16 z16Var2 = z16Var;
                                                switch (b22) {
                                                    case 0:
                                                        if (!z16Var2.I) {
                                                            z16Var2.m1.setVisibility(4);
                                                            z16Var2.n1.setVisibility(0);
                                                            break;
                                                        }
                                                        break;
                                                    default:
                                                        z16Var2.dismiss();
                                                        break;
                                                }
                                            }
                                        }, new c61((byte) 8, z16Var, z7));
                                    }
                                }
                            });
                            frameLayout2.addView(textView3, k1f.t(-1, 48, 8388611, 14, 0, 14, 0));
                            TextView textView4 = new TextView(getContext());
                            textView4.setGravity(17);
                            textView4.setTextSize(1, 14.0f);
                            textView4.setText(kh6.M0(z4 ? 2131745836 : 2131745832, null));
                            lxb.X(textView4, i4, iwbVar);
                            linearLayout.addView(textView4, k1f.t(-1, -2, 48, 24, 17, 24, 15));
                        }
                        byte b = 3;
                        if (chatInvite2.participants.isEmpty()) {
                            f = 24.0f;
                            z5 = false;
                        } else {
                            int min = Math.min(this.k1.participants.size(), 3);
                            rd0 rd0Var = new rd0(context, false);
                            rd0Var.setAvatarsTextSize(bm.M(20.0f));
                            rd0Var.setSize(bm.M(38.0f));
                            rd0Var.setCount(min);
                            rd0Var.setStepFactor(0.65f);
                            for (int i7 = 0; i7 < min; i7++) {
                                rd0Var.b(i7, njc.t0, this.k1.participants.get(i7));
                            }
                            rd0Var.a(false);
                            linearLayout.addView(rd0Var, k1f.t((int) (((min - 1) * 25.699999f) + 38.0f), 44, 17, 0, 2, 0, 4));
                            TextView textView5 = new TextView(context);
                            textView5.setTextSize(1, 13.0f);
                            lxb.X(textView5, nwb.r5, iwbVar);
                            textView5.setGravity(17);
                            if (min == 1) {
                                z5 = false;
                                format = y0(textView5, this.k1, 0).toString();
                            } else {
                                z5 = false;
                                if (min == 2) {
                                    format = kh6.a0("RequestToJoinMembersTwo", null, 2131745826, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1));
                                } else {
                                    if (i == 3) {
                                        f = 24.0f;
                                        format = kh6.a0("RequestToJoinMembersThree", null, 2131745827, y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), y0(textView5, this.k1, 2));
                                        z5 = false;
                                    } else {
                                        f = 24.0f;
                                        int max = Math.max(i - min, 2);
                                        z5 = false;
                                        format = String.format(kh6.J0(max, "RequestToJoinMembersAll"), y0(textView5, this.k1, 0), y0(textView5, this.k1, 1), Integer.valueOf(max));
                                    }
                                    textView5.setText(format);
                                    linearLayout.addView(textView5, k1f.t(-2, -2, 49, 10, 0, 10, 24));
                                }
                            }
                            f = 24.0f;
                            textView5.setText(format);
                            linearLayout.addView(textView5, k1f.t(-2, -2, 49, 10, 0, 10, 24));
                        }
                        TLRPC.ChatInvite chatInvite8 = this.k1;
                        if ((chatInvite8.channel && !chatInvite8.megagroup) || (we2.T(chatInvite8.chat) && !this.k1.chat.megagroup)) {
                            z5 = true;
                        }
                        TextView textView6 = new TextView(getContext());
                        int M5 = bm.M(f);
                        int i8 = nwb.Di;
                        int w03 = nwb.w0(i8, this.H0);
                        int i9 = nwb.Fi;
                        int w04 = nwb.w0(i9, this.H0);
                        pg0 i02 = nwb.i0(M5, M5, M5, M5, w03, w04, w04);
                        hxb M6 = lxb.M(i8);
                        hxb M7 = lxb.M(i9);
                        textView6.setBackground(i02);
                        lxb.j(textView6, i02, M6, M7, iwbVar);
                        w7f.b(textView6, 0.02f, 1.2f);
                        textView6.setEllipsize(TextUtils.TruncateAt.END);
                        textView6.setGravity(17);
                        textView6.setSingleLine(true);
                        textView6.setText(kh6.M0(z5 ? 2131746328 : 2131746327, null));
                        bh4.w(textView6, nwb.Hi, iwbVar, 1, 14.0f);
                        linearLayout.addView(textView6, k1f.t(-1, 48, 8388611, 14, 0, 14, 14));
                        textView6.setOnClickListener(new wz(this, j, b));
                        return;
                    }
                    v1aVar = nwb.g1;
                }
                quaVar.i(v1aVar);
                TLRPC.ChatInvite chatInvite72 = this.k1;
                if (chatInvite72 == null) {
                }
                isEmpty = TextUtils.isEmpty(str3);
                TextView textView7 = new TextView(context);
                textView7.setTextSize(1, 13.0f);
                int i42 = nwb.r5;
                lxb.X(textView7, i42, iwbVar);
                textView7.setSingleLine(true);
                TextUtils.TruncateAt truncateAt2 = TextUtils.TruncateAt.END;
                textView7.setEllipsize(truncateAt2);
                if (z4) {
                }
                textView7.setText(lowerCase);
                linearLayout.addView(textView7, k1f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
                if (!isEmpty) {
                }
                chatInvite2 = this.k1;
                if (chatInvite2 != null) {
                }
                FrameLayout frameLayout22 = new FrameLayout(getContext());
                linearLayout.addView(frameLayout22, k1f.o(-1, -2));
                RadialProgressView radialProgressView2 = new RadialProgressView(getContext(), iwbVar);
                this.n1 = radialProgressView2;
                int i52 = nwb.Di;
                radialProgressView2.setProgressColorKey(i52);
                radialProgressView2.setSize(bm.M(32.0f));
                radialProgressView2.setVisibility(4);
                frameLayout22.addView(radialProgressView2, k1f.e(48, 48, 17));
                TextView textView32 = new TextView(getContext());
                this.m1 = textView32;
                int M22 = bm.M(24.0f);
                int w05 = nwb.w0(i52, this.H0);
                int i62 = nwb.Fi;
                int w022 = nwb.w0(i62, this.H0);
                pg0 i03 = nwb.i0(M22, M22, M22, M22, w05, w022, w022);
                hxb M32 = lxb.M(i52);
                hxb M42 = lxb.M(i62);
                textView32.setBackground(i03);
                lxb.j(textView32, i03, M32, M42, iwbVar);
                textView32.setEllipsize(truncateAt2);
                textView32.setGravity(17);
                textView32.setSingleLine(true);
                textView32.setText(kh6.M0(z4 ? 2131745838 : 2131745834, null));
                lxb.X(textView32, nwb.Hi, iwbVar);
                textView32.setTextSize(1, 14.0f);
                textView32.setTypeface(bm.o());
                textView32.setOnClickListener(new View.OnClickListener() { // from class: w16
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        final z16 z16Var = z16.this;
                        TLRPC.Chat chat5 = z16Var.l1;
                        final byte b2 = 0;
                        bm.g3(new Runnable() { // from class: x16
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b2;
                                z16 z16Var2 = z16Var;
                                switch (b22) {
                                    case 0:
                                        if (!z16Var2.I) {
                                            z16Var2.m1.setVisibility(4);
                                            z16Var2.n1.setVisibility(0);
                                            break;
                                        }
                                        break;
                                    default:
                                        z16Var2.dismiss();
                                        break;
                                }
                            }
                        }, 400L);
                        TLRPC.ChatInvite chatInvite82 = z16Var.k1;
                        boolean z7 = z4;
                        if (chatInvite82 != null || chat5 == null) {
                            TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                            tL_messages_importChatInvite.hash = z16Var.i1;
                            ConnectionsManager.getInstance(z16Var.a).sendRequest(tL_messages_importChatInvite, new ce7(z16Var, j, z7, tL_messages_importChatInvite), 2);
                        } else {
                            final byte b22 = 1;
                            xi7.s1(z16Var.a).k(chat5.id, njc.h(z16Var.a).f(), null, null, true, new Runnable() { // from class: x16
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b222 = b22;
                                    z16 z16Var2 = z16Var;
                                    switch (b222) {
                                        case 0:
                                            if (!z16Var2.I) {
                                                z16Var2.m1.setVisibility(4);
                                                z16Var2.n1.setVisibility(0);
                                                break;
                                            }
                                            break;
                                        default:
                                            z16Var2.dismiss();
                                            break;
                                    }
                                }
                            }, new c61((byte) 8, z16Var, z7));
                        }
                    }
                });
                frameLayout22.addView(textView32, k1f.t(-1, 48, 8388611, 14, 0, 14, 0));
                TextView textView42 = new TextView(getContext());
                textView42.setGravity(17);
                textView42.setTextSize(1, 14.0f);
                textView42.setText(kh6.M0(z4 ? 2131745836 : 2131745832, null));
                lxb.X(textView42, i42, iwbVar);
                linearLayout.addView(textView42, k1f.t(-1, -2, 48, 24, 17, 24, 15));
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
        imageView2.setBackground(nwb.f0(nwb.w0(nwb.i6, this.H0), 1, -1));
        lxb.s(imageView2, nwb.yj, iwbVar, PorterDuff.Mode.SRC_ATOP);
        imageView2.setImageResource(R.drawable.ic_layer_close);
        imageView2.setOnClickListener(new tf5(this, (byte) 16));
        int M8 = bm.M(8.0f);
        imageView2.setPadding(M8, M8, M8, M8);
        frameLayout3.addView(imageView2, k1f.d(36, 36.0f, 8388661, 6.0f, 8.0f, 8.0f, 0.0f));
        lf0 lf0Var2 = new lf0(context);
        lf0Var2.setRoundRadius(bm.M(45.0f));
        linearLayout2.addView(lf0Var2, k1f.t(90, 90, 49, 0, 27, 0, 0));
        chatInvite = this.k1;
        if (chatInvite == null) {
        }
        qua quaVar2 = new qua(context);
        quaVar2.setTypeface(bm.o());
        quaVar2.setTextSize(20);
        int i32 = nwb.j5;
        lxb.W(quaVar2, i32, iwbVar);
        quaVar2.l(str4, false);
        quaVar2.setGravity(17);
        linearLayout2.addView(quaVar2, k1f.t(-2, -2, 49, 10, 10, 10, i <= 0 ? 0 : 20));
        if (!z) {
        }
        quaVar2.i(v1aVar);
        TLRPC.ChatInvite chatInvite722 = this.k1;
        if (chatInvite722 == null) {
        }
        isEmpty = TextUtils.isEmpty(str3);
        TextView textView72 = new TextView(context);
        textView72.setTextSize(1, 13.0f);
        int i422 = nwb.r5;
        lxb.X(textView72, i422, iwbVar);
        textView72.setSingleLine(true);
        TextUtils.TruncateAt truncateAt22 = TextUtils.TruncateAt.END;
        textView72.setEllipsize(truncateAt22);
        if (z4) {
        }
        textView72.setText(lowerCase);
        linearLayout2.addView(textView72, k1f.t(-2, -2, 49, 10, 0, 10, !isEmpty ? 0 : i2));
        if (!isEmpty) {
        }
        chatInvite2 = this.k1;
        if (chatInvite2 != null) {
        }
        FrameLayout frameLayout222 = new FrameLayout(getContext());
        linearLayout2.addView(frameLayout222, k1f.o(-1, -2));
        RadialProgressView radialProgressView22 = new RadialProgressView(getContext(), iwbVar);
        this.n1 = radialProgressView22;
        int i522 = nwb.Di;
        radialProgressView22.setProgressColorKey(i522);
        radialProgressView22.setSize(bm.M(32.0f));
        radialProgressView22.setVisibility(4);
        frameLayout222.addView(radialProgressView22, k1f.e(48, 48, 17));
        TextView textView322 = new TextView(getContext());
        this.m1 = textView322;
        int M222 = bm.M(24.0f);
        int w052 = nwb.w0(i522, this.H0);
        int i622 = nwb.Fi;
        int w0222 = nwb.w0(i622, this.H0);
        pg0 i032 = nwb.i0(M222, M222, M222, M222, w052, w0222, w0222);
        hxb M322 = lxb.M(i522);
        hxb M422 = lxb.M(i622);
        textView322.setBackground(i032);
        lxb.j(textView322, i032, M322, M422, iwbVar);
        textView322.setEllipsize(truncateAt22);
        textView322.setGravity(17);
        textView322.setSingleLine(true);
        textView322.setText(kh6.M0(z4 ? 2131745838 : 2131745834, null));
        lxb.X(textView322, nwb.Hi, iwbVar);
        textView322.setTextSize(1, 14.0f);
        textView322.setTypeface(bm.o());
        textView322.setOnClickListener(new View.OnClickListener() { // from class: w16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final z16 z16Var = z16.this;
                TLRPC.Chat chat52 = z16Var.l1;
                final byte b2 = 0;
                bm.g3(new Runnable() { // from class: x16
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b222 = b2;
                        z16 z16Var2 = z16Var;
                        switch (b222) {
                            case 0:
                                if (!z16Var2.I) {
                                    z16Var2.m1.setVisibility(4);
                                    z16Var2.n1.setVisibility(0);
                                    break;
                                }
                                break;
                            default:
                                z16Var2.dismiss();
                                break;
                        }
                    }
                }, 400L);
                TLRPC.ChatInvite chatInvite82 = z16Var.k1;
                boolean z7 = z4;
                if (chatInvite82 != null || chat52 == null) {
                    TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = new TLRPC.TL_messages_importChatInvite();
                    tL_messages_importChatInvite.hash = z16Var.i1;
                    ConnectionsManager.getInstance(z16Var.a).sendRequest(tL_messages_importChatInvite, new ce7(z16Var, j, z7, tL_messages_importChatInvite), 2);
                } else {
                    final byte b22 = 1;
                    xi7.s1(z16Var.a).k(chat52.id, njc.h(z16Var.a).f(), null, null, true, new Runnable() { // from class: x16
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b222 = b22;
                            z16 z16Var2 = z16Var;
                            switch (b222) {
                                case 0:
                                    if (!z16Var2.I) {
                                        z16Var2.m1.setVisibility(4);
                                        z16Var2.n1.setVisibility(0);
                                        break;
                                    }
                                    break;
                                default:
                                    z16Var2.dismiss();
                                    break;
                            }
                        }
                    }, new c61((byte) 8, z16Var, z7));
                }
            }
        });
        frameLayout222.addView(textView322, k1f.t(-1, 48, 8388611, 14, 0, 14, 0));
        TextView textView422 = new TextView(getContext());
        textView422.setGravity(17);
        textView422.setTextSize(1, 14.0f);
        textView422.setText(kh6.M0(z4 ? 2131745836 : 2131745832, null));
        lxb.X(textView422, i422, iwbVar);
        linearLayout2.addView(textView422, k1f.t(-1, -2, 48, 24, 17, 24, 15));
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
        b41Var.b.setText(kh6.M0(2131745825, null));
        b41Var.c.setText(z ? kh6.M0(2131745835, null) : kh6.M0(2131745831, null));
        m41Var.b(b41Var, 2750).j();
    }

    @Override // vy0
    public final void l0() {
        int w0;
        super.l0();
        try {
            if (this.F0 != this.h1 || (w0 = nwb.w0(nwb.d6, this.H0)) == this.F0) {
                return;
            }
            H(w0);
            this.h1 = this.F0;
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }
}
