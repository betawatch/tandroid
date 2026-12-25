// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wd2 extends un9 {
    public final vd2 i3;
    public boolean j3;
    public final Paint k3;
    public final /* synthetic */ xd2 l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wd2(xd2 xd2Var, Context context) {
        super(context, null);
        this.l3 = xd2Var;
        this.j3 = false;
        this.k3 = new Paint(1);
        vd2 vd2Var = new vd2(this);
        this.i3 = vd2Var;
        setAdapter(vd2Var);
        setLayoutManager(new bi6());
        setOnItemClickListener(new ud2(this));
        new j76(new k40(this, (byte) 4)).h(this);
    }

    public final void I1(TLRPC.TL_username tL_username, boolean z, boolean z2) {
        TLRPC.TL_username tL_username2;
        int min;
        xd2 xd2Var = this.l3;
        ArrayList arrayList = xd2Var.R;
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            if (arrayList.get(i2) == tL_username) {
                int i3 = i2 + 1;
                if (i2 < 0 || i2 >= arrayList.size() || (tL_username2 = (TLRPC.TL_username) arrayList.get(i2)) == null) {
                    return;
                }
                int i4 = -1;
                if (tL_username2.active != z) {
                    tL_username2.active = z;
                    if (z) {
                        int i5 = 0;
                        while (true) {
                            if (i5 >= arrayList.size()) {
                                i5 = -1;
                                break;
                            } else if (!((TLRPC.TL_username) arrayList.get(i5)).active) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        if (i5 >= 0) {
                            min = Math.max(0, i5 - 1);
                            i4 = min + 1;
                        }
                    } else {
                        int i6 = -1;
                        for (int i7 = 0; i7 < arrayList.size(); i7++) {
                            if (((TLRPC.TL_username) arrayList.get(i7)).active) {
                                i6 = i7;
                            }
                        }
                        if (i6 >= 0) {
                            min = Math.min(arrayList.size() - 1, i6 + 1);
                            i4 = min + 1;
                        }
                    }
                }
                int i8 = 0;
                while (true) {
                    if (i8 >= getChildCount()) {
                        break;
                    }
                    View childAt = getChildAt(i8);
                    if (RecyclerView.U(childAt) == i3) {
                        if (z2) {
                            cn.D3(childAt);
                        }
                        if (childAt instanceof uh1) {
                            uh1 uh1Var = (uh1) childAt;
                            uh1Var.setLoading(xd2Var.T.contains(tL_username2.username));
                            TLRPC.TL_username tL_username3 = uh1Var.w;
                            if (tL_username3 != null) {
                                uh1Var.a(tL_username3, uh1Var.x, true, uh1Var.y);
                            }
                        }
                    } else {
                        i8++;
                    }
                }
                if (i4 < 0 || i3 == i4) {
                    return;
                }
                int i9 = i4 - 1;
                vd2 vd2Var = this.i3;
                ArrayList arrayList2 = vd2Var.c.l3.R;
                if (i2 >= arrayList2.size() || i9 >= arrayList2.size()) {
                    return;
                }
                arrayList2.add(i9, (TLRPC.TL_username) arrayList2.remove(i2));
                vd2Var.j(i3, i4);
                while (i < arrayList2.size()) {
                    i++;
                    vd2Var.g(i);
                }
                return;
            }
        }
    }

    @Override // un9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int U;
        int size = this.l3.R.size();
        int i = ConnectionsManager.DEFAULT_DATACENTER_ID;
        int i2 = TLObject.FLAG_31;
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && (U = RecyclerView.U(childAt)) >= 1 && U <= size) {
                i = Math.min(childAt.getTop(), i);
                i2 = Math.max(childAt.getBottom(), i2);
            }
        }
        if (i < i2) {
            int u0 = d7c.u0(d7c.X5, this.r2);
            Paint paint = this.k3;
            paint.setColor(u0);
            canvas2 = canvas;
            canvas2.drawRect(0.0f, i, getWidth(), i2, paint);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // un9, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, -2137483649);
    }
}
