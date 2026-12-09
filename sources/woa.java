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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class woa implements ye9 {
    public final /* synthetic */ loa a;
    public final /* synthetic */ kra b;

    public woa(kra kraVar, loa loaVar) {
        this.b = kraVar;
        this.a = loaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0218  */
    @Override // ye9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        kra kraVar = this.b;
        wpa wpaVar = kraVar.d0;
        int i3 = 0;
        if (kraVar.r1) {
            return false;
        }
        loa loaVar = this.a;
        if (loaVar.h.getAdapter() == kraVar.V) {
            return false;
        }
        if (!kraVar.F1 || loaVar.F == 11) {
            int i4 = loaVar.F;
            if (i4 == 7 && (view2 instanceof kjc)) {
                if (wpaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= wpaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) wpaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= wpaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = wpaVar.d.participants.participants.get(i2);
                hf9 hf9Var = (hf9) view2.getParent();
                while (true) {
                    if (i3 >= hf9Var.getChildCount()) {
                        break;
                    }
                    View childAt = hf9Var.getChildAt(i3);
                    if (RecyclerView.S(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return kraVar.S0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof dna)) {
                return kraVar.R0(((dna) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof gna)) {
                return kraVar.R0(((gna) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof yma)) {
                return kraVar.R0(((yma) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof cz2)) {
                return kraVar.R0((pa7) ((cz2) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (kra.m0(i4) && kraVar.q())) && (view2 instanceof ora)) {
                pa7 messageObject = ((ora) view2).getMessageObject();
                if (messageObject != null) {
                    return kraVar.R0(messageObject, view2, loaVar.F, true);
                }
                return false;
            }
            int i5 = loaVar.F;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                kraVar.U.E(view2);
                return true;
            }
            vpa vpaVar = kraVar.T;
            ArrayList arrayList = vpaVar.d;
            kra kraVar2 = vpaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                kw1 kw1Var = new kw1(bundle);
                e eVar = kraVar2.y1;
                iwb iwbVar = kraVar2.I1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / dv7.J2));
                        profileActivity.U.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.U.setAlpha(0.0f);
                        profileActivity.U.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, iwbVar, kraVar2.getContext());
                        lxb.h(nwb.G8, iwbVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(kw1Var);
                            return z;
                        }
                        c8 c8Var = new c8(kraVar2.getContext(), false, false);
                        c8Var.k(kh6.M0(2131747477, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(dv7.p2);
                        c8Var.setOnClickListener(new zt8(vpaVar, (byte) 28));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(kraVar2.getContext(), false, false);
                        c8Var2.k(kh6.M0(2131746328, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(dv7.p2);
                        c8Var2.setOnClickListener(new ue((Object) vpaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(kw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, iwbVar, kraVar2.getContext());
                lxb.h(nwb.G8, iwbVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            ooa ooaVar = loaVar.h;
            ve9 ve9Var = ooaVar.U0;
            if (ve9Var != null) {
                ve9Var.d(i, view2);
                return true;
            }
            we9 we9Var = ooaVar.V0;
            if (we9Var != null) {
                we9Var.c(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // ye9
    public final void j() {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    @Override // ye9
    public final void o(float f) {
        e eVar = this.b.y1;
        if (eVar != null) {
            Point point = bm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
