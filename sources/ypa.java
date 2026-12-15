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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ypa implements rf9 {
    public final /* synthetic */ npa a;
    public final /* synthetic */ nsa b;

    public ypa(nsa nsaVar, npa npaVar) {
        this.b = nsaVar;
        this.a = npaVar;
    }

    @Override // rf9
    public final void e() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    @Override // rf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        nsa nsaVar = this.b;
        yqa yqaVar = nsaVar.d0;
        int i3 = 0;
        if (nsaVar.r1) {
            return false;
        }
        npa npaVar = this.a;
        if (npaVar.h.getAdapter() == nsaVar.V) {
            return false;
        }
        if (!nsaVar.F1 || npaVar.F == 11) {
            int i4 = npaVar.F;
            if (i4 == 7 && (view2 instanceof tkc)) {
                if (yqaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= yqaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) yqaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= yqaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = yqaVar.d.participants.participants.get(i2);
                ag9 ag9Var = (ag9) view2.getParent();
                while (true) {
                    if (i3 >= ag9Var.getChildCount()) {
                        break;
                    }
                    View childAt = ag9Var.getChildAt(i3);
                    if (RecyclerView.T(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return nsaVar.S0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof foa)) {
                return nsaVar.R0(((foa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof ioa)) {
                return nsaVar.R0(((ioa) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof boa)) {
                return nsaVar.R0(((boa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof mz2)) {
                return nsaVar.R0((xa7) ((mz2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (nsa.m0(i4) && nsaVar.q())) && (view2 instanceof qsa)) {
                xa7 messageObject = ((qsa) view2).getMessageObject();
                if (messageObject != null) {
                    return nsaVar.R0(messageObject, view2, npaVar.F, true);
                }
                return false;
            }
            int i5 = npaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                nsaVar.U.E(view2);
                return true;
            }
            xqa xqaVar = nsaVar.T;
            ArrayList arrayList = xqaVar.d;
            nsa nsaVar2 = xqaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                gw1 gw1Var = new gw1(bundle);
                e eVar = nsaVar2.y1;
                rxb rxbVar = nsaVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / ov7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, rxbVar, nsaVar2.getContext());
                        xyb.h(vxb.A8, rxbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(gw1Var);
                            return z;
                        }
                        c8 c8Var = new c8(nsaVar2.getContext(), false, false);
                        c8Var.k(fi6.M0(2131747453, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(ov7.p2);
                        c8Var.setOnClickListener(new mu8(xqaVar, (byte) 29));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(nsaVar2.getContext(), false, false);
                        c8Var2.k(fi6.M0(2131746304, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(ov7.p2);
                        c8Var2.setOnClickListener(new ue((Object) xqaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(gw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, rxbVar, nsaVar2.getContext());
                xyb.h(vxb.A8, rxbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            qpa qpaVar = npaVar.h;
            of9 of9Var = qpaVar.U0;
            if (of9Var != null) {
                of9Var.c(i, view2);
                return true;
            }
            pf9 pf9Var = qpaVar.V0;
            if (pf9Var != null) {
                pf9Var.g(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // rf9
    public final void h(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
