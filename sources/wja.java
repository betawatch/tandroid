// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class wja extends h94 {
    public final xpa X;
    public final /* synthetic */ vja Y;
    public final /* synthetic */ tla Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wja(tla tlaVar, vja vjaVar) {
        super(100, false);
        this.Z = tlaVar;
        this.Y = vjaVar;
        this.X = new xpa();
    }

    @Override // h94
    public final xpa B1(int i) {
        int i2;
        int i3;
        vb9 adapter = this.Y.h.getAdapter();
        tla tlaVar = this.Z;
        kla[] klaVarArr = tlaVar.i1;
        TLRPC.Document I0 = (adapter != tlaVar.H || klaVarArr[5].a.isEmpty()) ? null : ((z77) klaVarArr[5].a.get(i)).I0();
        xpa xpaVar = this.X;
        xpaVar.b = 100.0f;
        xpaVar.a = 100.0f;
        if (I0 != null) {
            TLRPC.PhotoSize y = le4.y(I0.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                xpaVar.a = i2;
                xpaVar.b = i3;
            }
            ArrayList<jvb> arrayList = I0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                jvb jvbVar = arrayList.get(i4);
                if ((jvbVar instanceof ovb) || (jvbVar instanceof qvb)) {
                    xpaVar.a = jvbVar.w;
                    xpaVar.b = jvbVar.h;
                    break;
                }
            }
        }
        return xpaVar;
    }

    @Override // va5, cc9
    public final void S(xh2 xh2Var, oc9 oc9Var, View view, x4 x4Var) {
        super.S(xh2Var, oc9Var, view, x4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = x4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        jt2 jt2Var = collectionItemInfo != null ? new jt2((Object) collectionItemInfo, (byte) 2) : null;
        if (jt2Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) jt2Var.b;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // l86
    public final void y0(oc9 oc9Var, int[] iArr) {
        super.y0(oc9Var, iArr);
        vja vjaVar = this.Y;
        int i = vjaVar.y;
        if (i == 0 || tla.n0(i)) {
            iArr[1] = Math.max(iArr[1], xla.a(1) << 1);
        } else if (vjaVar.y == 1) {
            iArr[1] = Math.max(iArr[1], pm.M(56.0f) << 1);
        }
    }

    @Override // cc9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
