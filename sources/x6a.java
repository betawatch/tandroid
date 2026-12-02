// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class x6a extends zy0 {
    public TLRPC.Chat O1;
    public final TLRPC.User P1;
    public final yd Q1;
    public TLObject R1;
    public final FrameLayout S1;
    public final p6a T1;
    public final r6a U1;
    public final w6a V1;
    public final w6a W1;
    public final w6a X1;
    public final o51 Y1;
    public qec Z1;
    public Context a2;

    public x6a(Activity activity, TLRPC.Chat chat, TLRPC.User user, yd ydVar, atb atbVar) {
        super(2, atbVar, (Context) activity, true);
        this.A1 = gl.M(12.0f);
        this.O0 = true;
        this.O1 = chat;
        this.P1 = user;
        this.R1 = user;
        this.Q1 = ydVar;
        dgc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.S1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = gl.M(20.0f);
        int i = etb.O5;
        ShapeDrawable b0 = etb.b0(M, etb.v0(i, this.H0));
        ytb M2 = cub.M(i);
        frameLayout2.setBackground(b0);
        cub.j(frameLayout2, b0, M2, null, atbVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = etb.P5;
        cub.s(imageView, i2, atbVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, vxe.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        p6a p6aVar = new p6a(activity);
        this.T1 = p6aVar;
        cub.X(p6aVar, etb.R5, atbVar);
        cub.D(p6aVar, i2, atbVar);
        p6aVar.setTextSize(1, 15.0f);
        p6aVar.setSingleLine(true);
        p6aVar.setBackground(null);
        p6aVar.setCursorWidth(1.5f);
        p6aVar.setGravity(or7.w1);
        p6aVar.setClipToPadding(true);
        p6aVar.setPadding(gl.M(46.0f), 0, gl.M(16.0f), 0);
        p6aVar.setTranslationY(-gl.M(0.66f));
        p6aVar.setInputType(p6aVar.getInputType() | TLObject.FLAG_19);
        p6aVar.setImeOptions(33554435);
        p6aVar.setTextIsSelectable(false);
        p6aVar.setOnEditorActionListener(new j(this, (byte) 23));
        p6aVar.addTextChangedListener(new q6a(this));
        p6aVar.setHint(ue6.M0(2131745472, null));
        frameLayout2.addView(p6aVar, vxe.e(-1, -1, or7.D1));
        frameLayout.addView(frameLayout2, vxe.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.k1));
        float f = this.s0 / gl.p;
        viewGroup.addView(frameLayout, max, vxe.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        r6a r6aVar = new r6a(activity);
        this.U1 = r6aVar;
        ne0 ne0Var = new ne0(activity);
        ne0Var.setImageDrawable(new t69(R.raw.utyan_empty, gl.M(130.0f), gl.M(130.0f)));
        r6aVar.addView(ne0Var, vxe.e(or7.N1, or7.N1, 17));
        w6a w6aVar = new w6a(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        byte b = 12;
        w6aVar.e.add(new n0a(this, b));
        this.V1 = w6aVar;
        w6a w6aVar2 = new w6a(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        w6aVar2.e.add(new n0a(this, b));
        this.W1 = w6aVar2;
        w6a w6aVar3 = new w6a(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        w6aVar3.e.add(new n0a(this, b));
        this.X1 = w6aVar3;
        ub9 ub9Var = this.j1;
        int i3 = this.s0;
        ub9Var.setPadding(i3, 0, i3, gl.M(68.0f));
        this.j1.setClipToPadding(false);
        this.j1.setOnItemClickListener(new l89(this, (byte) 4));
        s6a s6aVar = new s6a(this);
        s6aVar.m = false;
        s6aVar.C = false;
        s6aVar.o(q53.h);
        s6aVar.n(350L);
        this.j1.setItemAnimator(s6aVar);
        this.j1.addOnLayoutChangeListener(new t6a(this));
        this.j1.j(new u6a(this));
        this.b.addView(new v6a(this, getContext()), vxe.e(-1, 68, 87));
        o51 o51Var = new o51(atbVar, getContext(), true);
        o51Var.setRoundRadius(24);
        this.Y1 = o51Var;
        o51Var.setColor(etb.v0(etb.r7, this.H0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.s0 / gl.p) + 10.0f;
        viewGroup2.addView(o51Var, vxe.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        o51Var.setOnClickListener(new is8(this, (byte) 20));
        qec qecVar = this.Z1;
        if (qecVar != null) {
            qecVar.O(false);
        }
        w6aVar.b();
        w6aVar2.b();
    }

    @Override // zy0
    public final tb9 B0(ub9 ub9Var) {
        qec qecVar = new qec(ub9Var, getContext(), this.a, 0, false, new cn8(this, (byte) 17), this.H0);
        this.Z1 = qecVar;
        return qecVar;
    }

    @Override // zy0
    public final CharSequence E0() {
        return ue6.M0(2131754195, null);
    }

    public final void T0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getContext() != null) {
            this.a2 = getContext();
        }
        if (this.a2 != null) {
            if (tL_inputCheckPasswordSRP != null && !ae2.T(this.O1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                fg7.s1(this.a).R(this.a2, this.O1.id, S, new nt((Object) this, (Object) user, (Object) tL_inputCheckPasswordSRP, (Object) twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (ae2.T(this.O1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tL_channels_editCreator.channel = tL_inputChannel;
                TLRPC.Chat chat = this.O1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tL_channels_editCreator.channel = new TLRPC.TL_inputChannelEmpty();
            }
            tL_channels_editCreator.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
            tL_channels_editCreator.user_id = fg7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new tn0((Object) this, (Object) tL_inputCheckPasswordSRP, (Object) user, (Object) twoStepVerificationActivity, (Object) tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i = ae2.V(this.O1) ? 2131748746 : 2131748737;
        float M = gl.M(32.0f);
        o51 o51Var = this.Y1;
        float max = Math.max(M, ((o51Var.getWidth() > 0 ? o51Var.getWidth() : gl.q.x - gl.M(20.0f)) - gl.M(16.0f)) - o51Var.getTextPaint().measureText(ue6.M0(i, null)));
        TLObject tLObject = this.R1;
        o51Var.i(ue6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof TLRPC.User ? rgc.l((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "", o51Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -gl.M(64.0f);
        int i = 0;
        while (true) {
            ub9 ub9Var = this.j1;
            if (i >= ub9Var.getChildCount()) {
                break;
            }
            View childAt = ub9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.S1.setTranslationY(f);
    }

    @Override // yx0, android.app.Dialog, android.content.DialogInterface, kg0
    public final void dismiss() {
        super.dismiss();
        this.V1.a();
        this.W1.a();
        this.X1.a();
    }

    @Override // yx0
    public final void l0() {
        try {
            super.l0();
            o51 o51Var = this.Y1;
            if (o51Var != null) {
                o51Var.setColor(etb.v0(etb.r7, this.H0));
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
