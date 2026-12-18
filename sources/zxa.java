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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zxa implements sm9 {
    public final /* synthetic */ qxa a;
    public final /* synthetic */ m0b b;

    public zxa(m0b m0bVar, qxa qxaVar) {
        this.b = m0bVar;
        this.a = qxaVar;
    }

    @Override // sm9
    public final void e() {
        e eVar = this.b.i1;
        if (eVar != null) {
            Point point = cm.q;
            if (point.x > point.y) {
                eVar.finishPreviewFragment();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0217  */
    @Override // sm9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean f(float f, float f2, int i, View view) {
        boolean z;
        int i2;
        View view2 = view;
        m0b m0bVar = this.b;
        yya yyaVar = m0bVar.Q;
        int i3 = 0;
        if (m0bVar.r0()) {
            return false;
        }
        qxa qxaVar = this.a;
        if (qxaVar.h.getAdapter() == m0bVar.L) {
            return false;
        }
        if (!m0bVar.p1 || qxaVar.y == 11) {
            int i4 = qxaVar.y;
            if (i4 == 7 && (view2 instanceof wtc)) {
                if (yyaVar.e.isEmpty()) {
                    i2 = i;
                } else {
                    if (i >= yyaVar.e.size()) {
                        return false;
                    }
                    i2 = ((Integer) yyaVar.e.get(i)).intValue();
                }
                if (i2 < 0 || i2 >= yyaVar.d.participants.participants.size()) {
                    return false;
                }
                TLRPC.ChatParticipant chatParticipant = yyaVar.d.participants.participants.get(i2);
                bn9 bn9Var = (bn9) view2.getParent();
                while (true) {
                    if (i3 >= bn9Var.getChildCount()) {
                        break;
                    }
                    View childAt = bn9Var.getChildAt(i3);
                    if (RecyclerView.U(childAt) == i) {
                        view2 = childAt;
                        break;
                    }
                    i3++;
                }
                return m0bVar.T0(chatParticipant, true, view2);
            }
            if (i4 == 1 && (view2 instanceof jwa)) {
                return m0bVar.S0(((jwa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 3 && (view2 instanceof mwa)) {
                return m0bVar.S0(((mwa) view2).getMessage(), view2, 0, true);
            }
            if ((i4 == 2 || i4 == 4) && (view2 instanceof fwa)) {
                return m0bVar.S0(((fwa) view2).getMessage(), view2, 0, true);
            }
            if (i4 == 5 && (view2 instanceof r03)) {
                return m0bVar.S0((ug7) ((r03) view2).getParentObject(), view2, 0, true);
            }
            if ((i4 == 0 || (m0b.l0(i4) && m0bVar.p())) && (view2 instanceof p0b)) {
                ug7 messageObject = ((p0b) view2).getMessageObject();
                if (messageObject != null) {
                    return m0bVar.S0(messageObject, view2, qxaVar.y, true);
                }
                return false;
            }
            int i5 = qxaVar.y;
            if (i5 != 10) {
                if (i5 != 11) {
                    return false;
                }
                m0bVar.K.E(view2);
                return true;
            }
            xya xyaVar = m0bVar.J;
            ArrayList arrayList = xyaVar.d;
            m0b m0bVar2 = xyaVar.f;
            if (i >= 0 && i < arrayList.size()) {
                TLObject tLObject = (TLObject) arrayList.get(i);
                Bundle bundle = new Bundle();
                boolean z2 = tLObject instanceof TLRPC.Chat;
                if (z2) {
                    bundle.putLong("chat_id", ((TLRPC.Chat) tLObject).id);
                } else if (tLObject instanceof TLRPC.User) {
                    bundle.putLong("user_id", ((TLRPC.User) tLObject).id);
                }
                zw1 zw1Var = new zw1(bundle);
                e eVar = m0bVar2.i1;
                f6c f6cVar = m0bVar2.s1;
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
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(measuredWidth, measuredHeight) / v18.J2));
                        profileActivity.X.setBackground(new BitmapDrawable(createBitmap));
                        profileActivity.X.setAlpha(0.0f);
                        profileActivity.X.setVisibility(0);
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, f6cVar, m0bVar2.getContext());
                        m7c.h(j6c.A8, f6cVar, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        if (z2) {
                            if (!(tLObject instanceof TLRPC.User)) {
                                return z;
                            }
                            eVar.presentFragmentAsPreview(zw1Var);
                            return z;
                        }
                        c8 c8Var = new c8(m0bVar2.getContext(), false, false);
                        c8Var.k(on6.M0(2131747417, null), R.drawable.msg_channel, null);
                        c8Var.setMinimumWidth(v18.p2);
                        c8Var.setOnClickListener(new wya(xyaVar, (byte) 0));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        c8 c8Var2 = new c8(m0bVar2.getContext(), false, false);
                        c8Var2.k(on6.M0(2131746268, null), R.drawable.msg_addbot, null);
                        c8Var2.setMinimumWidth(v18.p2);
                        c8Var2.setOnClickListener(new ve((Object) xyaVar, tLObject, i, (byte) 16));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var2);
                        eVar.presentFragmentAsPreviewWithMenu(zw1Var, actionBarPopupWindow$ActionBarPopupWindowLayout);
                        return z;
                    }
                }
                z = true;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout2 = new ActionBarPopupWindow$ActionBarPopupWindowLayout(R.drawable.popup_fixed_alert, 2, f6cVar, m0bVar2.getContext());
                m7c.h(j6c.A8, f6cVar, actionBarPopupWindow$ActionBarPopupWindowLayout2);
                if (z2) {
                }
            }
        } else {
            txa txaVar = qxaVar.h;
            pm9 pm9Var = txaVar.X0;
            if (pm9Var != null) {
                pm9Var.d(i, view2);
                return true;
            }
            qm9 qm9Var = txaVar.Y0;
            if (qm9Var != null) {
                qm9Var.f(0.0f, 0.0f, i, view2);
                return true;
            }
        }
        return true;
    }

    @Override // sm9
    public final void j(float f) {
        e eVar = this.b.i1;
        if (eVar != null) {
            Point point = cm.q;
            if (point.x > point.y) {
                eVar.movePreviewFragment(f);
            }
        }
    }
}
