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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class zra implements sh9 {
    public final /* synthetic */ qra a;
    public final /* synthetic */ kua b;

    public zra(kua kuaVar, qra qraVar) {
        this.b = kuaVar;
        this.a = qraVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0217  */
    @Override // sh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        kua kuaVar = this.b;
        ysa ysaVar = kuaVar.N;
        int i3 = 0;
        if (kuaVar.s0()) {
            return false;
        }
        qra qraVar = this.a;
        if (qraVar.h.getAdapter() == kuaVar.I) {
            return false;
        }
        if (!kuaVar.o1 || qraVar.y == 11) {
            int i4 = qraVar.y;
            if (i4 == 7 && (view2 instanceof wnc)) {
                if (ysaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= ysaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) ysaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= ysaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = ysaVar.d.participants.participants.get(i2);
                bi9 bi9Var = (bi9) view2.getParent();
                while (true) {
                    if (i3 >= bi9Var.getChildCount()) {
                        break;
                    }
                    View childAt = bi9Var.getChildAt(i3);
                    if (RecyclerView.U(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return kuaVar.U0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof jqa)) {
                return kuaVar.T0(((jqa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof mqa)) {
                return kuaVar.T0(((mqa) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof fqa)) {
                return kuaVar.T0(((fqa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof jz2)) {
                return kuaVar.T0((fc7) ((jz2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (kua.m0(i4) && kuaVar.p())) && (view2 instanceof nua)) {
                fc7 messageObject = ((nua) view2).getMessageObject();
                if (messageObject != null) {
                    return kuaVar.T0(messageObject, view2, qraVar.y, true);
                }
                return false;
            }
            int i5 = qraVar.y;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                kuaVar.H.E(view2);
                return true;
            }
            xsa xsaVar = kuaVar.G;
            ArrayList arrayList = xsaVar.d;
            kua kuaVar2 = xsaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                zv1 zv1Var = new zv1(bundle);
                e eVar = kuaVar2.h1;
                k0c k0cVar = kuaVar2.r1;
                if (eVar instanceof ProfileActivity) {
                    ProfileActivity profileActivity = (ProfileActivity) eVar;
                    if (profileActivity.U != null) {
                        int measuredWidth = (int) (profileActivity.fragmentView.getMeasuredWidth() / 6.0f);
                        z = true;
                        int measuredHeight = (int) (profileActivity.fragmentView.getMeasuredHeight() / 6.0f);
                        Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        canvas.scale(0.16666667f, 0.16666667f);
                        profileActivity.fragmentView.draw(canvas);
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / xw7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, k0cVar, kuaVar2.getContext());
                        r1c.h(p0c.A8, k0cVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(zv1Var);
                            return z;
                        }
                        c8 c8Var = new c8(kuaVar2.getContext(), false, false);
                        c8Var.k(wi6.M0(2131747404, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(xw7.p2);
                        c8Var.setOnClickListener(new wsa(xsaVar, (byte) 0));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(kuaVar2.getContext(), false, false);
                        c8Var2.k(wi6.M0(2131746254, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(xw7.p2);
                        c8Var2.setOnClickListener(new ue((Object) xsaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(zv1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, k0cVar, kuaVar2.getContext());
                r1c.h(p0c.A8, k0cVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            tra traVar = qraVar.h;
            ph9 ph9Var = traVar.U0;
            if (ph9Var != null) {
                ph9Var.e(i, view2);
                return true;
            }
            qh9 qh9Var = traVar.V0;
            if (qh9Var != null) {
                qh9Var.f(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // sh9
    public final void g() {
        e eVar = this.b.h1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // sh9
    public final void m(float f) {
        e eVar = this.b.h1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
