// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class xoa implements bf9 {
    public final /* synthetic */ ooa a;
    public final /* synthetic */ uqa b;

    public xoa(uqa uqaVar, ooa ooaVar) {
        this.b = uqaVar;
        this.a = ooaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0219  */
    @Override // bf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        uqa uqaVar = this.b;
        jpa jpaVar = uqaVar.Q;
        int i3 = 0;
        if (uqaVar.t0()) {
            return false;
        }
        ooa ooaVar = this.a;
        if (ooaVar.h.getAdapter() == uqaVar.L) {
            return false;
        }
        if (!uqaVar.r1 || ooaVar.y == 11) {
            int i4 = ooaVar.y;
            if (i4 == 7 && (view2 instanceof y5f)) {
                if (jpaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= jpaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) jpaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= jpaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = jpaVar.d.participants.participants.get(i2);
                kf9 kf9Var = (kf9) view2.getParent();
                while (true) {
                    if (i3 >= kf9Var.getChildCount()) {
                        break;
                    }
                    View childAt = kf9Var.getChildAt(i3);
                    if (RecyclerView.U(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return uqaVar.V0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof hna)) {
                return uqaVar.U0(((hna) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof kna)) {
                return uqaVar.U0(((kna) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof dna)) {
                return uqaVar.U0(((dna) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof qy2)) {
                return uqaVar.U0((xa7) ((qy2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (uqa.n0(i4) && uqaVar.p())) && (view2 instanceof xqa)) {
                xa7 messageObject = ((xqa) view2).getMessageObject();
                if (messageObject != null) {
                    return uqaVar.U0(messageObject, view2, ooaVar.y, true);
                }
                return false;
            }
            int i5 = ooaVar.y;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                uqaVar.K.E(view2);
                return true;
            }
            ipa ipaVar = uqaVar.J;
            ArrayList arrayList = ipaVar.d;
            uqa uqaVar2 = ipaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof tub;
                if (z2) {
                    bundle.putLong("chat_id", ((tub) tLObject).id);
                } else if (tLObject instanceof qzc) {
                    bundle.putLong("user_id", ((qzc) tLObject).id);
                }
                yv1 yv1Var = new yv1(bundle);
                e eVar = uqaVar2.k1;
                wie wieVar = uqaVar2.u1;
                if (eVar instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) eVar;
                    if (profileActivity.X != null) {
                        int measuredWidth = (int) (profileActivity.fragmentView.getMeasuredWidth() / 6.0f);
                        z = true;
                        int measuredHeight = (int) (profileActivity.fragmentView.getMeasuredHeight() / 6.0f);
                        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        canvas.scale(0.16666667f, 0.16666667f);
                        profileActivity.fragmentView.draw(canvas);
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / yv7.J2));
                        profileActivity.X.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.X.setAlpha(0.0f);
                        profileActivity.X.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, wieVar, uqaVar2.getContext());
                        cke.h(aje.A8, wieVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof qzc)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(yv1Var);
                            return z;
                        }
                        a8 a8Var = new a8(uqaVar2.getContext(), false, false);
                        a8Var.k(ki6.M0(2131747376, null), R.drawable.msg_channel, null);
                        a8Var.setMinimumWidth(yv7.p2);
                        a8Var.setOnClickListener(new dja(ipaVar, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                        a8 a8Var2 = new a8(uqaVar2.getContext(), false, false);
                        a8Var2.k(ki6.M0(2131746226, null), R.drawable.msg_addbot, null);
                        a8Var2.setMinimumWidth(yv7.p2);
                        a8Var2.setOnClickListener(new yf((Object) ipaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(yv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, wieVar, uqaVar2.getContext());
                cke.h(aje.A8, wieVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            roa roaVar = ooaVar.h;
            ye9 ye9Var = roaVar.X0;
            if (ye9Var != null) {
                ye9Var.f(i, view2);
                return true;
            }
            ze9 ze9Var = roaVar.Y0;
            if (ze9Var != null) {
                ze9Var.e(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // bf9
    public final void j() {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = nm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // bf9
    public final void p(float f) {
        e eVar = this.b.k1;
        if (eVar != null) {
            Point point = nm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
