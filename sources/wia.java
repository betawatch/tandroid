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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wia extends k01 {
    public TLRPC.Chat R1;
    public final TLRPC.User S1;
    public final ce T1;
    public TLObject U1;
    public final FrameLayout V1;
    public final oia W1;
    public final qia X1;
    public final via Y1;
    public final via Z1;
    public final via a2;
    public final f71 b2;
    public ksc c2;
    public Context d2;

    public wia(Activity activity, TLRPC.Chat chat, TLRPC.User user, ce ceVar, f6c f6cVar) {
        super(2, f6cVar, (Context) activity, true);
        this.D1 = cm.M(12.0f);
        this.R0 = true;
        this.R1 = chat;
        this.S1 = user;
        this.U1 = user;
        this.T1 = ceVar;
        ztc.h(this.a).f();
        FrameLayout frameLayout = new FrameLayout(activity);
        this.V1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(activity);
        int M = cm.M(20.0f);
        int i = j6c.I5;
        ShapeDrawable Y = j6c.Y(M, j6c.u0(i, this.K0));
        i7c M2 = m7c.M(i);
        frameLayout2.setBackground(Y);
        m7c.j(frameLayout2, Y, M2, null, f6cVar);
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.smiles_inputsearch);
        int i2 = j6c.J5;
        m7c.s(imageView, i2, f6cVar, PorterDuff.Mode.SRC_IN);
        frameLayout2.addView(imageView, zdf.d(24, 24.0f, 19, 11.0f, 0.0f, 0.0f, 0.0f));
        oia oiaVar = new oia(activity);
        this.W1 = oiaVar;
        m7c.X(oiaVar, j6c.L5, f6cVar);
        m7c.D(oiaVar, i2, f6cVar);
        oiaVar.setTextSize(1, 15.0f);
        oiaVar.setSingleLine(true);
        oiaVar.setBackground(null);
        oiaVar.setCursorWidth(1.5f);
        oiaVar.setGravity(v18.w1);
        oiaVar.setClipToPadding(true);
        oiaVar.setPadding(cm.M(46.0f), 0, cm.M(16.0f), 0);
        oiaVar.setTranslationY(-cm.M(0.66f));
        oiaVar.setInputType(oiaVar.getInputType() | TLObject.FLAG_19);
        oiaVar.setImeOptions(33554435);
        oiaVar.setTextIsSelectable(false);
        oiaVar.setOnEditorActionListener(new t6(this, (byte) 24));
        oiaVar.addTextChangedListener(new pia(this));
        oiaVar.setHint(on6.M0(2131745361, null));
        frameLayout2.addView(oiaVar, zdf.e(-1, -1, v18.D1));
        frameLayout.addView(frameLayout2, zdf.d(-1, 40.0f, 23, 11.0f, 0.0f, 11.0f, 0.0f));
        ViewGroup viewGroup = this.b;
        int max = Math.max(0, viewGroup.indexOfChild(this.n1));
        float f = this.v0 / cm.p;
        viewGroup.addView(frameLayout, max, zdf.d(-1, 64.0f, 55, f, 0.0f, f, 0.0f));
        qia qiaVar = new qia(activity);
        this.X1 = qiaVar;
        xf0 xf0Var = new xf0(activity);
        xf0Var.setImageDrawable(new bi9(R.raw.utyan_empty, cm.M(130.0f), cm.M(130.0f)));
        qiaVar.addView(xf0Var, zdf.e(v18.N1, v18.N1, 17));
        via viaVar = new via(this.a, chat.id, new TLRPC.TL_channelParticipantsAdmins());
        byte b = 25;
        viaVar.e.add(new w0a(this, b));
        this.Y1 = viaVar;
        via viaVar2 = new via(this.a, chat.id, new TLRPC.TL_channelParticipantsRecent());
        viaVar2.e.add(new w0a(this, b));
        this.Z1 = viaVar2;
        via viaVar3 = new via(this.a, chat.id, new TLRPC.TL_channelParticipantsSearch());
        viaVar3.e.add(new w0a(this, b));
        this.a2 = viaVar3;
        bn9 bn9Var = this.m1;
        int i3 = this.v0;
        bn9Var.setPadding(i3, 0, i3, cm.M(68.0f));
        this.m1.setClipToPadding(false);
        this.m1.setOnItemClickListener(new fj9(this, (byte) 5));
        ria riaVar = new ria(this);
        riaVar.m = false;
        riaVar.C = false;
        riaVar.o(i83.h);
        riaVar.n(350L);
        this.m1.setItemAnimator(riaVar);
        this.m1.addOnLayoutChangeListener(new sia(this));
        this.m1.l(new tia(this));
        this.b.addView(new uia(this, getContext()), zdf.e(-1, 68, 87));
        f71 f71Var = new f71(f6cVar, getContext(), true);
        f71Var.setRoundRadius(24);
        this.b2 = f71Var;
        f71Var.setColor(j6c.u0(j6c.l7, this.K0));
        U0(false);
        ViewGroup viewGroup2 = this.b;
        float f2 = (this.v0 / cm.p) + 10.0f;
        viewGroup2.addView(f71Var, zdf.d(-1, 48.0f, 87, f2, 10.0f, f2, 10.0f));
        f71Var.setOnClickListener(new b19(this, b));
        ksc kscVar = this.c2;
        if (kscVar != null) {
            kscVar.O(false);
        }
        viaVar.b();
        viaVar2.b();
    }

    @Override // k01
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, false, new zx8(this, (byte) 18), this.K0);
        this.c2 = kscVar;
        return kscVar;
    }

    @Override // k01
    public final CharSequence E0() {
        return on6.M0(2131754195, null);
    }

    public final void T0(TLRPC.User user, TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP, TwoStepVerificationActivity twoStepVerificationActivity) {
        if (getContext() != null) {
            this.d2 = getContext();
        }
        if (this.d2 != null) {
            if (tL_inputCheckPasswordSRP != null && !dg2.T(this.R1)) {
                e S = LaunchActivity.S();
                if (S == null) {
                    return;
                }
                ep7.s1(this.a).R(this.d2, this.R1.id, S, new ou((Object) this, (Object) user, (Object) tL_inputCheckPasswordSRP, (Object) twoStepVerificationActivity, (byte) 21), null);
                return;
            }
            TLRPC.TL_channels_editCreator tL_channels_editCreator = new TLRPC.TL_channels_editCreator();
            if (dg2.T(this.R1)) {
                TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                tL_channels_editCreator.channel = tL_inputChannel;
                TLRPC.Chat chat = this.R1;
                tL_inputChannel.channel_id = chat.id;
                tL_inputChannel.access_hash = chat.access_hash;
            } else {
                tL_channels_editCreator.channel = new TLRPC.TL_inputChannelEmpty();
            }
            tL_channels_editCreator.password = tL_inputCheckPasswordSRP != null ? tL_inputCheckPasswordSRP : new TLRPC.TL_inputCheckPasswordEmpty();
            tL_channels_editCreator.user_id = ep7.s1(this.a).q1(user);
            ConnectionsManager.getInstance(this.a).sendRequest(tL_channels_editCreator, new hp0((Object) this, (Object) tL_inputCheckPasswordSRP, (Object) user, (Object) twoStepVerificationActivity, (Object) tL_channels_editCreator, (byte) 16));
        }
    }

    public final void U0(boolean z) {
        int i = dg2.V(this.R1) ? 2131748685 : 2131748676;
        float M = cm.M(32.0f);
        f71 f71Var = this.b2;
        float max = Math.max(M, ((f71Var.getWidth() > 0 ? f71Var.getWidth() : cm.q.x - cm.M(20.0f)) - cm.M(16.0f)) - f71Var.getTextPaint().measureText(on6.M0(i, null)));
        TLObject tLObject = this.U1;
        f71Var.i(on6.a0(null, null, i, TextUtils.ellipsize(tLObject instanceof TLRPC.User ? muc.l((TLRPC.User) tLObject) : tLObject instanceof TLRPC.Chat ? ((TLRPC.Chat) tLObject).title : "", f71Var.getTextPaint(), max, TextUtils.TruncateAt.MIDDLE)), z, true);
    }

    public final void V0() {
        float f = -cm.M(64.0f);
        int i = 0;
        while (true) {
            bn9 bn9Var = this.m1;
            if (i >= bn9Var.getChildCount()) {
                break;
            }
            View childAt = bn9Var.getChildAt(i);
            if (childAt.getId() == 3) {
                f = childAt.getY();
                break;
            }
            i++;
        }
        this.V1.setTranslationY(f);
    }

    @Override // jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        this.Y1.a();
        this.Z1.a();
        this.a2.a();
    }

    @Override // jz0
    public final void k0() {
        try {
            super.k0();
            f71 f71Var = this.b2;
            if (f71Var != null) {
                f71Var.setColor(j6c.u0(j6c.l7, this.K0));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }
}
