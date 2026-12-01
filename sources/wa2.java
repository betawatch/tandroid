// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class wa2 extends e implements jr7 {
    public LinearLayout E;
    public LinearLayout F;
    public LinearLayout G;
    public m86 H;
    public vpb I;
    public lqb J;
    public oha K;
    public va2 L;
    public boolean M;
    public ArrayList N;
    public ArrayList O;
    public ff1 P;
    public ArrayList Q;
    public LinearLayout R;
    public mi5 S;
    public zpb T;
    public lqb U;
    public sa2 V;
    public boolean W;
    public boolean X;
    public TLRPC.Chat Y;
    public TLRPC.ChatFull Z;
    public oa2 a;
    public long a0;
    public l7 b;
    public boolean b0;
    public EditTextBoldCursor c;
    public boolean c0;
    public lqb d;
    public boolean d0;
    public mi5 e;
    public boolean e0;
    public mi5 f;
    public oha f0;
    public ArrayList g0;
    public qa2 h;
    public ae6 h0;
    public int i0;
    public String j0;
    public sy1 k0;
    public boolean l0;
    public TLRPC.TL_chatInviteExported m0;
    public u1 n;
    public boolean n0;
    public boolean o0;
    public HashMap p0;
    public dw5 q0;
    public nqa r;
    public ja2 r0;
    public LinearLayout s;
    public Boolean s0;
    public boolean t0;
    public x69 w;
    public x69 x;
    public LinearLayout y;

    public final void a0() {
        boolean z;
        nqa nqaVar = this.r;
        if (!this.W && this.b.length() <= 0) {
            ArrayList arrayList = this.O;
            z = false;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    TLRPC.TL_username tL_username = (TLRPC.TL_username) arrayList.get(i);
                    if (tL_username == null || !tL_username.active || TextUtils.isEmpty(tL_username.username)) {
                    }
                }
            }
            nqaVar.a(z, true);
        }
        z = true;
        nqaVar.a(z, true);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ctb.m6));
        hashSet.add(Integer.valueOf(ctb.U7));
        hashSet.add(Integer.valueOf(ctb.T7));
        hashSet.add(Integer.valueOf(ctb.S7));
        hashSet.add(Integer.valueOf(ctb.R7));
        hashSet.add(Integer.valueOf(ctb.Q7));
        hashSet.add(Integer.valueOf(ctb.P7));
        hashSet.add(Integer.valueOf(ctb.O7));
        hashSet.add(Integer.valueOf(ctb.J7));
        hashSet.add(Integer.valueOf(ctb.y6));
        hashSet.add(Integer.valueOf(ctb.J6));
        hashSet.add(Integer.valueOf(ctb.z6));
        hashSet.add(Integer.valueOf(ctb.h7));
        hashSet.add(Integer.valueOf(ctb.g7));
        hashSet.add(Integer.valueOf(ctb.b7));
        hashSet.add(Integer.valueOf(ctb.w6));
        hashSet.add(Integer.valueOf(ctb.L6));
        hashSet.add(Integer.valueOf(ctb.t8));
        hashSet.add(Integer.valueOf(ctb.A8));
    }

    public final void b0(String str) {
        if (str == null || str.length() <= 0) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
        }
        sy1 sy1Var = this.k0;
        if (sy1Var != null) {
            gl.r(sy1Var);
            this.k0 = null;
            this.j0 = null;
            if (this.i0 != 0) {
                getConnectionsManager().cancelRequest(this.i0, true);
            }
        }
        this.l0 = false;
        if (str != null) {
            if (str.startsWith("_") || str.endsWith("_")) {
                this.h.setText(ve6.M0(2131748655, null));
                this.h.setTextColorByKey(ctb.p7);
                return;
            }
            for (int i = 0; i < str.length(); i++) {
                char charAt = str.charAt(i);
                if (i == 0 && charAt >= '0' && charAt <= '9') {
                    boolean z = this.b0;
                    qa2 qa2Var = this.h;
                    if (z) {
                        qa2Var.setText(ve6.M0(2131748651, null));
                    } else {
                        qa2Var.setText(ve6.M0(2131748650, null));
                    }
                    this.h.setTextColorByKey(ctb.p7);
                    return;
                }
                if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                    this.h.setText(ve6.M0(2131748655, null));
                    this.h.setTextColorByKey(ctb.p7);
                    return;
                }
            }
        }
        if (str == null || str.length() < 4) {
            boolean z2 = this.b0;
            qa2 qa2Var2 = this.h;
            if (z2) {
                qa2Var2.setText(ve6.M0(2131748653, null));
            } else {
                qa2Var2.setText(ve6.M0(2131748652, null));
            }
            this.h.setTextColorByKey(ctb.p7);
            return;
        }
        int length = str.length();
        qa2 qa2Var3 = this.h;
        if (length > 32) {
            qa2Var3.setText(ve6.M0(2131748654, null));
            this.h.setTextColorByKey(ctb.p7);
            return;
        }
        qa2Var3.setText(ve6.M0(2131748668, null));
        this.h.setTextColorByKey(ctb.F6);
        this.j0 = str;
        sy1 sy1Var2 = new sy1(this, str, (byte) 26);
        this.k0 = sy1Var2;
        gl.e3(sy1Var2, 300L);
    }

    public final void c0(boolean z) {
        TLRPC.TL_messages_exportChatInvite tL_messages_exportChatInvite = new TLRPC.TL_messages_exportChatInvite();
        tL_messages_exportChatInvite.legacy_revoke_permanent = true;
        tL_messages_exportChatInvite.peer = getMessagesController().j1(-this.a0);
        getConnectionsManager().bindRequestToGuid(getConnectionsManager().sendRequest(tL_messages_exportChatInvite, new e91((byte) 3, this, z)), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final View createView(Context context) {
        byte b = 1;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(R.drawable.ic_ab_back);
        this.simpleActionBar.setActionBarMenuOnItemClick(new na2(this, context));
        this.r = this.simpleActionBar.C(1, ve6.M0(2131745666, null), null, null);
        this.n = new u1(context, (byte) 9);
        this.a = new oa2(this, context, this.n, this.resourceProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(this.a, uxe.g());
        this.fragmentView = frameLayout;
        this.a.setFillViewport(true);
        this.a.setDrawBackground(true);
        this.a.setOverScrollMode(0);
        this.a.addView(this.n, new FrameLayout.LayoutParams(-1, -2));
        this.n.setOrientation(1);
        boolean z = this.o0;
        if (z) {
            this.simpleActionBar.setTitle(ve6.M0(2131743577, null));
        } else {
            boolean z2 = this.b0;
            kqa kqaVar = this.simpleActionBar;
            if (z2) {
                kqaVar.setTitle(ve6.M0(2131752255, null));
            } else {
                kqaVar.setTitle(ve6.M0(2131749146, null));
            }
        }
        LinearLayout linearLayout = new LinearLayout(context);
        this.s = linearLayout;
        linearLayout.setOrientation(1);
        this.n.addView(this.s, uxe.o(-1, -2));
        mi5 mi5Var = new mi5(context, 23);
        this.f = mi5Var;
        mi5Var.setHeight(46);
        boolean z3 = this.b0;
        mi5 mi5Var2 = this.f;
        if (z3) {
            mi5Var2.setText(ve6.M0(2131752233, null));
        } else {
            mi5Var2.setText(ve6.M0(2131749137, null));
        }
        this.s.addView(this.f);
        x69 x69Var = new x69(context, false);
        this.x = x69Var;
        if (this.b0) {
            x69Var.b(ve6.M0(2131752291, null), ve6.M0(2131752290, null), false, this.W);
        } else {
            x69Var.b(ve6.M0(2131748387, null), ve6.M0(2131748386, null), false, this.W);
        }
        this.s.addView(this.x, uxe.o(-1, -2));
        this.x.setOnClickListener(new ma2(this, b));
        x69 x69Var2 = new x69(context, false);
        this.w = x69Var2;
        if (this.b0) {
            x69Var2.b(ve6.M0(2131752280, null), ve6.M0(2131752277, null), false, !this.W);
        } else {
            x69Var2.b(ve6.M0(2131748384, null), ve6.M0(2131748383, null), false, !this.W);
        }
        this.s.addView(this.w, uxe.o(-1, -2));
        this.w.setOnClickListener(new ma2(this, (byte) 2));
        oha ohaVar = new oha(context, (mm9) null);
        this.K = ohaVar;
        this.n.addView(ohaVar, uxe.o(-1, -2));
        if (z) {
            this.x.setVisibility(8);
            this.w.setVisibility(8);
            this.K.setVisibility(8);
            this.f.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.E = linearLayout2;
        linearLayout2.setOrientation(1);
        this.n.addView(this.E, uxe.o(-1, -2));
        mi5 mi5Var3 = new mi5(context, 23);
        this.e = mi5Var3;
        this.E.addView(mi5Var3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        this.F = linearLayout3;
        linearLayout3.setOrientation(0);
        this.E.addView(this.F, uxe.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setText(getMessagesController().N2 + "/");
        this.c.setTextSize(1, 18.0f);
        EditTextBoldCursor editTextBoldCursor2 = this.c;
        int i = ctb.H6;
        aub.D(editTextBoldCursor2, i, null);
        EditTextBoldCursor editTextBoldCursor3 = this.c;
        int i2 = ctb.G6;
        aub.X(editTextBoldCursor3, i2, null);
        this.c.setMaxLines(1);
        this.c.setLines(1);
        this.c.setEnabled(false);
        this.c.setBackground(null);
        this.c.setPadding(0, 0, 0, 0);
        this.c.setSingleLine(true);
        this.c.setInputType(163840);
        this.c.setImeOptions(6);
        this.F.addView(this.c, uxe.o(-2, 36));
        l7 l7Var = new l7(b, context, this);
        this.b = l7Var;
        l7Var.setTextSize(1, 18.0f);
        aub.D(this.b, i, null);
        aub.X(this.b, i2, null);
        this.b.setMaxLines(1);
        this.b.setLines(1);
        this.b.setBackground(null);
        this.b.setPadding(0, 0, 0, 0);
        this.b.setSingleLine(true);
        this.b.setInputType(163872);
        this.b.setImeOptions(6);
        this.b.setHint(ve6.M0(2131752223, null));
        aub.v(this.b, i2, null);
        this.b.setCursorSize(gl.M(20.0f));
        this.b.setCursorWidth(1.5f);
        this.F.addView(this.b, uxe.o(-1, 36));
        this.b.addTextChangedListener(new b7(this, (byte) 11));
        LinearLayout linearLayout4 = new LinearLayout(context);
        this.G = linearLayout4;
        linearLayout4.setOrientation(1);
        this.E.addView(this.G, uxe.o(-1, -2));
        m86 m86Var = new m86(context, this, null, true, ae2.T(this.Y));
        this.H = m86Var;
        m86Var.setDelegate(new pa2(this, context));
        this.H.d(0, null, false);
        this.G.addView(this.H);
        qa2 qa2Var = new qa2(this, context, this.resourceProvider);
        this.h = qa2Var;
        qa2Var.setBottomPadding(6);
        this.n.addView(this.h, uxe.o(-2, -2));
        lqb lqbVar = new lqb(12, this.resourceProvider, context);
        this.d = lqbVar;
        lqbVar.setImportantForAccessibility(1);
        this.n.addView(this.d, uxe.o(-1, -2));
        ae6 ae6Var = new ae6(context);
        this.h0 = ae6Var;
        this.n.addView(ae6Var, uxe.o(-1, -2));
        LinearLayout linearLayout5 = new LinearLayout(context);
        this.y = linearLayout5;
        linearLayout5.setOrientation(1);
        this.n.addView(this.y, uxe.o(-1, -2));
        oha ohaVar2 = new oha(context, (mm9) null);
        this.f0 = ohaVar2;
        this.n.addView(ohaVar2, uxe.o(-1, -2));
        u1 u1Var = this.n;
        va2 va2Var = new va2(this, context);
        this.L = va2Var;
        u1Var.addView(va2Var, uxe.o(-1, -2));
        this.L.setVisibility((this.W || this.O.isEmpty()) ? 8 : 0);
        vpb vpbVar = new vpb(context);
        this.I = vpbVar;
        vpbVar.o(R.drawable.msg_link2, ve6.M0(2131748441, null), false);
        this.I.setOnClickListener(new ma2(this, (byte) 3));
        this.n.addView(this.I, uxe.o(-1, -2));
        lqb lqbVar2 = new lqb(12, this.resourceProvider, context);
        this.J = lqbVar2;
        this.n.addView(lqbVar2, uxe.o(-1, -2));
        sa2 sa2Var = new sa2(this, context, this.Y, context);
        this.V = sa2Var;
        TLRPC.ChatFull chatFull = this.Z;
        sa2Var.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        sa2 sa2Var2 = this.V;
        TLRPC.ChatFull chatFull2 = this.Z;
        lqb lqbVar3 = sa2Var2.e;
        boolean V = ae2.V(sa2Var2.n);
        boolean t0 = ae2.t0(sa2Var2.n);
        if (chatFull2 == null || chatFull2.guard_bot_id == 0) {
            lqbVar3.setText(ve6.M0(V ? 2131752260 : t0 ? 2131749149 : 2131749152, null));
        } else {
            lqbVar3.setText(gl.N2(ve6.a0(null, null, V ? 2131752259 : t0 ? 2131749148 : 2131749151, "@" + bh3.q(fg7.s1(bgc.t0).X1(Long.valueOf(chatFull2.guard_bot_id)))), ctb.Zl, null, new uj5(chatFull2, this, (byte) 14), false));
        }
        this.n.addView(this.V);
        LinearLayout linearLayout6 = new LinearLayout(context);
        this.R = linearLayout6;
        linearLayout6.setOrientation(1);
        this.n.addView(this.R);
        mi5 mi5Var4 = new mi5(context, 23);
        this.S = mi5Var4;
        mi5Var4.setHeight(46);
        this.S.setText(ve6.M0(2131745583, null));
        this.R.addView(this.S, uxe.o(-1, -2));
        zpb zpbVar = new zpb(context);
        this.T = zpbVar;
        zpbVar.f(ve6.M0(2131745781, null), this.c0, false);
        this.T.setOnClickListener(new ma2(this, (byte) 4));
        this.R.addView(this.T, uxe.o(-1, -2));
        this.U = new lqb(12, this.resourceProvider, context);
        if (!this.b0 || ae2.n0(this.Y)) {
            this.U.setText(ve6.M0(2131745779, null));
        } else {
            this.U.setText(ve6.M0(2131745780, null));
        }
        this.R.addView(this.U, uxe.o(-1, -2));
        String K = ae2.K(this.Y, true);
        if (!this.W && K != null) {
            this.n0 = true;
            this.b.setText(K);
            this.b.setSelection(K.length());
            this.n0 = false;
        }
        g0();
        return this.fragmentView;
    }

    public final void d0() {
        boolean z;
        ArrayList<TLRPC.TL_username> arrayList;
        gl.e3(this.r0, 200L);
        if (getParentActivity() != null) {
            final byte b = 1;
            String K = ae2.K(this.Y, true);
            final byte b2 = 0;
            if (!this.W) {
                l7 l7Var = this.b;
                if (K != null ? !K.equalsIgnoreCase(l7Var.getText().toString()) : l7Var.length() != 0) {
                    if (this.b.length() != 0 && !this.l0) {
                        Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                        if (vibrator != null) {
                            vibrator.vibrate(200L);
                        }
                        gl.A3(this.h);
                        f0(false);
                        return;
                    }
                }
            }
            if (K == null) {
                K = "";
            }
            String obj = this.W ? "" : this.b.getText().toString();
            final byte b3 = 2;
            if (!K.equals(obj)) {
                if (!ae2.T(this.Y)) {
                    getMessagesController().R(getParentActivity(), this.a0, this, new qi7(this) { // from class: ka2
                        public final /* synthetic */ wa2 b;

                        {
                            this.b = this;
                        }

                        @Override // qi7
                        public final void run(long j) {
                            byte b4 = b;
                            wa2 wa2Var = this.b;
                            switch (b4) {
                                case 0:
                                    if (j != 0) {
                                        wa2Var.a0 = j;
                                        wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j));
                                        wa2Var.d0();
                                        break;
                                    }
                                    break;
                                case 1:
                                    if (j != 0) {
                                        wa2Var.a0 = j;
                                        wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j));
                                        wa2Var.d0();
                                        break;
                                    }
                                    break;
                                default:
                                    if (j != 0) {
                                        wa2Var.a0 = j;
                                        wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j));
                                        fg7 messagesController = wa2Var.getMessagesController();
                                        long j2 = -wa2Var.a0;
                                        TLRPC.Chat chat = wa2Var.Y;
                                        boolean z2 = wa2Var.c0;
                                        chat.noforwards = z2;
                                        messagesController.r5(j2, 0, z2, null);
                                        wa2Var.d0();
                                        break;
                                    }
                                    break;
                            }
                        }
                    }, null);
                    return;
                }
                fg7 messagesController = getMessagesController();
                long j = this.a0;
                ja2 ja2Var = new ja2(this, b);
                ja2 ja2Var2 = new ja2(this, b3);
                messagesController.getClass();
                TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                tL_channels_updateUsername.channel = messagesController.h1(j);
                tL_channels_updateUsername.username = obj;
                messagesController.getConnectionsManager().sendRequest(tL_channels_updateUsername, new fd7(messagesController, j, obj, ja2Var, this, tL_channels_updateUsername, ja2Var2), 64);
                return;
            }
            if (!this.W || (arrayList = this.Y.usernames) == null || arrayList.isEmpty()) {
                z = true;
            } else if (this.t0) {
                z = false;
            } else {
                this.t0 = true;
                boolean z2 = false;
                for (int i = 0; i < this.Y.usernames.size(); i++) {
                    TLRPC.TL_username tL_username = this.Y.usernames.get(i);
                    if (tL_username != null && tL_username.active && !tL_username.editable) {
                        z2 = true;
                    }
                }
                if (z2) {
                    TLRPC.TL_channels_deactivateAllUsernames tL_channels_deactivateAllUsernames = new TLRPC.TL_channels_deactivateAllUsernames();
                    tL_channels_deactivateAllUsernames.channel = fg7.i1(this.Y);
                    getConnectionsManager().sendRequest(tL_channels_deactivateAllUsernames, new ia2(this, b3));
                } else {
                    this.t0 = false;
                }
                z = !z2;
            }
            if (z) {
                TLRPC.Chat chat = this.Y;
                if (chat.noforwards != this.c0) {
                    if (!ae2.T(chat)) {
                        f0(true);
                        getMessagesController().R(getParentActivity(), this.a0, this, new qi7(this) { // from class: ka2
                            public final /* synthetic */ wa2 b;

                            {
                                this.b = this;
                            }

                            @Override // qi7
                            public final void run(long j2) {
                                byte b4 = b3;
                                wa2 wa2Var = this.b;
                                switch (b4) {
                                    case 0:
                                        if (j2 != 0) {
                                            wa2Var.a0 = j2;
                                            wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j2));
                                            wa2Var.d0();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        if (j2 != 0) {
                                            wa2Var.a0 = j2;
                                            wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j2));
                                            wa2Var.d0();
                                            break;
                                        }
                                        break;
                                    default:
                                        if (j2 != 0) {
                                            wa2Var.a0 = j2;
                                            wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j2));
                                            fg7 messagesController2 = wa2Var.getMessagesController();
                                            long j22 = -wa2Var.a0;
                                            TLRPC.Chat chat2 = wa2Var.Y;
                                            boolean z22 = wa2Var.c0;
                                            chat2.noforwards = z22;
                                            messagesController2.r5(j22, 0, z22, null);
                                            wa2Var.d0();
                                            break;
                                        }
                                        break;
                                }
                            }
                        }, null);
                        return;
                    }
                    fg7 messagesController2 = getMessagesController();
                    long j2 = -this.a0;
                    TLRPC.Chat chat2 = this.Y;
                    boolean z3 = this.c0;
                    chat2.noforwards = z3;
                    messagesController2.r5(j2, 0, z3, null);
                }
                if (this.V != null) {
                    if (getParentActivity() == null) {
                        return;
                    }
                    if (!this.b0 && !ae2.T(this.Y)) {
                        sa2 sa2Var = this.V;
                        if (sa2Var.f || sa2Var.h) {
                            getMessagesController().R(getParentActivity(), this.a0, this, new qi7(this) { // from class: ka2
                                public final /* synthetic */ wa2 b;

                                {
                                    this.b = this;
                                }

                                @Override // qi7
                                public final void run(long j22) {
                                    byte b4 = b2;
                                    wa2 wa2Var = this.b;
                                    switch (b4) {
                                        case 0:
                                            if (j22 != 0) {
                                                wa2Var.a0 = j22;
                                                wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j22));
                                                wa2Var.d0();
                                                break;
                                            }
                                            break;
                                        case 1:
                                            if (j22 != 0) {
                                                wa2Var.a0 = j22;
                                                wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j22));
                                                wa2Var.d0();
                                                break;
                                            }
                                            break;
                                        default:
                                            if (j22 != 0) {
                                                wa2Var.a0 = j22;
                                                wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(j22));
                                                fg7 messagesController22 = wa2Var.getMessagesController();
                                                long j222 = -wa2Var.a0;
                                                TLRPC.Chat chat22 = wa2Var.Y;
                                                boolean z22 = wa2Var.c0;
                                                chat22.noforwards = z22;
                                                messagesController22.r5(j222, 0, z22, null);
                                                wa2Var.d0();
                                                break;
                                            }
                                            break;
                                    }
                                }
                            }, null);
                            return;
                        }
                    }
                    if (this.Y.join_to_send != this.V.f) {
                        fg7 messagesController3 = getMessagesController();
                        long j3 = this.a0;
                        TLRPC.Chat chat3 = this.Y;
                        boolean z4 = this.V.f;
                        chat3.join_to_send = z4;
                        messagesController3.getClass();
                        TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                        tL_channels_toggleJoinToSend.channel = messagesController3.h1(j3);
                        tL_channels_toggleJoinToSend.enabled = z4;
                        Object obj2 = null;
                        messagesController3.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new l95(messagesController3, obj2, obj2, (byte) 22), 64);
                    }
                    if (this.Y.join_request != this.V.h || this.X) {
                        fg7 messagesController4 = getMessagesController();
                        long j4 = this.a0;
                        TLRPC.Chat chat4 = this.Y;
                        boolean z5 = this.V.h;
                        chat4.join_request = z5;
                        messagesController4.q5(j4, 0L, z5, this.X, false, null, null);
                    }
                }
                finishFragment();
            }
        }
    }

    @Override // jr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == nr7.T) {
            TLRPC.ChatFull chatFull = (TLRPC.ChatFull) objArr[0];
            if (chatFull.id == this.a0) {
                this.Z = chatFull;
                this.m0 = chatFull.exported_invite;
                g0();
                return;
            }
            return;
        }
        if (i == nr7.y1) {
            if ((-this.a0) == ((Long) objArr[0]).longValue()) {
                xn5 xn5Var = this.parentLayout;
                if (xn5Var == null || xn5Var.getLastFragment() != this) {
                    removeSelfFromStack();
                } else {
                    finishFragment();
                }
            }
        }
    }

    public final void e0() {
        if (getParentActivity() == null) {
            return;
        }
        p76 p76Var = new p76(2, this.currentAccount, null, getParentActivity(), this);
        p76Var.m2 = this.b0;
        p76Var.y2 = new ja2(this, (byte) 0);
        showDialog(p76Var);
    }

    public final void f0(boolean z) {
        if (!z) {
            gl.r(this.r0);
        }
        nqa nqaVar = this.r;
        if (nqaVar != null) {
            nqaVar.b(z);
        }
    }

    public final void g0() {
        if (this.K == null) {
            return;
        }
        int i = 8;
        if (this.W || this.d0 || !getUserConfig().p()) {
            lqb lqbVar = this.d;
            int i2 = ctb.B6;
            lqbVar.setTag(Integer.valueOf(i2));
            aub.X(this.d.getTextView(), i2, null);
            boolean z = this.o0;
            oha ohaVar = this.K;
            if (z) {
                ohaVar.setVisibility(8);
            } else {
                ohaVar.setVisibility(0);
            }
            this.f0.setVisibility(8);
            this.y.setVisibility(8);
            this.E.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.b0;
            lqb lqbVar2 = this.d;
            boolean z3 = this.W;
            if (z2) {
                lqbVar2.setText(ve6.M0(z3 ? 2131752289 : 2131752224, null));
                this.e.setText(this.W ? ve6.M0(2131752367, null) : ve6.M0(2131752349, null));
            } else {
                lqbVar2.setText(ve6.M0(z3 ? 2131748385 : 2131748382, null));
                this.e.setText(this.W ? ve6.M0(2131752367, null) : ve6.M0(2131752349, null));
            }
            this.F.setVisibility(this.W ? 8 : 0);
            this.G.setVisibility(this.W ? 0 : 8);
            this.R.setVisibility(0);
            this.I.setVisibility(0);
            this.J.setVisibility(0);
            this.E.setPadding(0, 0, 0, this.W ? 0 : gl.M(7.0f));
            m86 m86Var = this.H;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.m0;
            m86Var.setLink(tL_chatInviteExported != null ? tL_chatInviteExported.link : null);
            this.H.c(this.m0, this.a0);
            qa2 qa2Var = this.h;
            qa2Var.setVisibility((this.W || qa2Var.a.length() == 0) ? 8 : 0);
            TLRPC.ChatFull N0 = getMessagesController().N0(this.a0);
            this.J.setText(ve6.M0((N0 != null && N0.paid_media_allowed && ae2.V(getMessagesController().M0(Long.valueOf(this.a0)))) ? 2131748439 : 2131748440, null));
        } else {
            this.d.setText(ve6.M0(2131752506, null));
            lqb lqbVar3 = this.d;
            int i3 = ctb.p7;
            lqbVar3.setTag(Integer.valueOf(i3));
            aub.X(this.d.getTextView(), i3, null);
            this.E.setVisibility(8);
            this.h.setVisibility(8);
            this.K.setVisibility(8);
            this.f0.setVisibility(0);
            boolean z4 = this.e0;
            ae6 ae6Var = this.h0;
            if (z4) {
                ae6Var.setVisibility(0);
                this.y.setVisibility(8);
            } else {
                ae6Var.setVisibility(8);
                this.y.setVisibility(0);
            }
        }
        this.w.a(!this.W);
        this.x.a(this.W);
        this.b.clearFocus();
        sa2 sa2Var = this.V;
        if (sa2Var != null) {
            sa2Var.setVisibility((!this.b0 || this.W) ? 0 : 8);
            sa2 sa2Var2 = this.V;
            TLRPC.ChatFull chatFull = this.Z;
            sa2Var2.c((chatFull == null || chatFull.linked_chat_id == 0 || this.b0) ? false : true);
        }
        va2 va2Var = this.L;
        if (va2Var != null) {
            if (!this.W && !this.O.isEmpty()) {
                i = 0;
            }
            va2Var.setVisibility(i);
        }
        a0();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final h3a getScrollViewForSimpleGlass() {
        return this.a;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        int i = ctb.i6;
        arrayList.add(new cub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub((View) null, 4, new Class[]{trb.class}, new String[]{"textView"}, (Drawable[]) null, (bub) null, ctb.p7));
        arrayList.add(new cub((View) null, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        LinearLayout linearLayout = this.s;
        int i2 = ctb.d6;
        arrayList.add(new cub(linearLayout, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.E, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.T, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.T, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.M6));
        arrayList.add(new cub(this.T, 0, new Class[]{zpb.class}, new String[]{"checkBox"}, (Drawable[]) null, (bub) null, ctb.N6));
        arrayList.add(new cub(this.y, 1, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i2));
        arrayList.add(new cub(this.h0, 0, new Class[]{ae6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bub) null, ctb.h6));
        arrayList.add(new cub(this.w, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.x, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        arrayList.add(new cub(this.I, TLObject.FLAG_12, (Class[]) null, (Paint) null, (Drawable[]) null, (bub) null, i));
        return arrayList;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onBecomeFullyVisible() {
        l7 l7Var;
        super.onBecomeFullyVisible();
        if (!this.o0 || (l7Var = this.b) == null) {
            return;
        }
        l7Var.requestFocus();
        gl.F3(this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x004d, code lost:
    
        if (r2 == null) goto L10;
     */
    @Override // org.telegram.ui.ActionBar.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onFragmentCreate() {
        boolean z = this.o0;
        ArrayList arrayList = this.O;
        TLRPC.Chat M0 = getMessagesController().M0(Long.valueOf(this.a0));
        this.Y = M0;
        if (M0 == null) {
            TLRPC.Chat Q = getMessagesStorage().Q(this.a0);
            this.Y = Q;
            if (Q != null) {
                getMessagesController().a4(this.Y, true);
                if (this.Z == null) {
                    TLRPC.ChatFull F0 = getMessagesStorage().F0(this.a0, ae2.T(this.Y), new CountDownLatch(1), false, false, 0);
                    this.Z = F0;
                }
            }
            return false;
        }
        this.W = (z || ae2.t0(this.Y)) ? false : true;
        this.b0 = ae2.T(this.Y) && !this.Y.megagroup;
        TLRPC.Chat chat = this.Y;
        this.c0 = chat.noforwards;
        if ((z && !ae2.t0(chat)) || (this.W && this.Y.creator)) {
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            getConnectionsManager().sendRequest(tL_channels_checkUsername, new ia2(this, (byte) 3));
        }
        if (this.W && this.Z != null) {
            getMessagesController().e3(this.classGuid, this.a0, true);
        }
        if (this.Y != null) {
            this.N.clear();
            arrayList.clear();
            for (int i = 0; i < this.Y.usernames.size(); i++) {
                if (this.Y.usernames.get(i).active) {
                    arrayList.add(this.Y.usernames.get(i));
                }
            }
            for (int i2 = 0; i2 < this.Y.usernames.size(); i2++) {
                if (!this.Y.usernames.get(i2).active) {
                    arrayList.add(this.Y.usernames.get(i2));
                }
            }
        }
        getNotificationCenter().b(this, nr7.T);
        getNotificationCenter().b(this, nr7.y1);
        return super.onFragmentCreate();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, nr7.T);
        getNotificationCenter().n(this, nr7.y1);
        gl.z2(getParentActivity(), this.classGuid);
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onResume() {
        super.onResume();
        gl.W2(getParentActivity(), this.classGuid);
        TLRPC.ChatFull chatFull = this.Z;
        if (chatFull != null) {
            TLRPC.TL_chatInviteExported tL_chatInviteExported = chatFull.exported_invite;
            this.m0 = tL_chatInviteExported;
            this.H.setLink(tL_chatInviteExported == null ? null : tL_chatInviteExported.link);
            this.H.c(this.m0, this.a0);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void onThemeColorsChanged() {
        try {
            ae6 ae6Var = this.h0;
            if (ae6Var != null && ae6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(ctb.w0(null, ctb.h6, false));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
        try {
            super.onThemeColorsChanged();
            LinearLayout linearLayout = this.y;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.y.getChildAt(i);
                    if (childAt instanceof jb) {
                        jb jbVar = (jb) childAt;
                        jbVar.d.p(jbVar.f);
                        jbVar.a.invalidate();
                    }
                }
            }
            dw5 dw5Var = this.q0;
            if (dw5Var != null) {
                dw5Var.updateColors();
            }
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }

    @Override // org.telegram.ui.ActionBar.e
    public final boolean useSimpleActionBar() {
        return true;
    }
}
