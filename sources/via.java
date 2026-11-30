// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class via extends z74 {
    public final cpa X;
    public final /* synthetic */ uia Y;
    public final /* synthetic */ sla Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public via(sla slaVar, uia uiaVar) {
        super(100, false);
        this.Z = slaVar;
        this.Y = uiaVar;
        this.X = new cpa();
    }

    @Override // z74
    public final cpa B1(int i) {
        int i2;
        int i3;
        r99 adapter = this.Y.h.getAdapter();
        sla slaVar = this.Z;
        hla[] hlaVarArr = slaVar.w1;
        TLRPC.Document F0 = (adapter != slaVar.R || hlaVarArr[5].a.isEmpty()) ? null : ((y57) hlaVarArr[5].a.get(i)).F0();
        cpa cpaVar = this.X;
        cpaVar.b = 100.0f;
        cpaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = tc4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                cpaVar.a = i2;
                cpaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    cpaVar.a = documentAttribute.w;
                    cpaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return cpaVar;
    }

    @Override // r65, y99
    public final void S(wh2 wh2Var, ka9 ka9Var, View view, v4 v4Var) {
        super.S(wh2Var, ka9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        t05 t05Var = collectionItemInfo != null ? new t05(collectionItemInfo) : null;
        if (t05Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) t05Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // a66
    public final void y0(ka9 ka9Var, int[] iArr) {
        super.y0(ka9Var, iArr);
        uia uiaVar = this.Y;
        int i = uiaVar.F;
        if (i == 0 || sla.j0(i)) {
            iArr[1] = Math.max(iArr[1], wla.a(1) << 1);
        } else if (uiaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], gl.M(56.0f) << 1);
        }
    }

    @Override // y99
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
