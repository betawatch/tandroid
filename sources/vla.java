// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vla extends r94 {
    public final fsa X;
    public final /* synthetic */ ula Y;
    public final /* synthetic */ toa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vla(toa toaVar, ula ulaVar) {
        super(100, false);
        this.Z = toaVar;
        this.Y = ulaVar;
        this.X = new fsa();
    }

    @Override // r94
    public final fsa B1(int i) {
        int i2;
        int i3;
        rc9 adapter = this.Y.h.getAdapter();
        toa toaVar = this.Z;
        ioa[] ioaVarArr = toaVar.w1;
        TLRPC.Document F0 = (adapter != toaVar.R || ioaVarArr[5].a.isEmpty()) ? null : ((s87) ioaVarArr[5].a.get(i)).F0();
        fsa fsaVar = this.X;
        fsaVar.b = 100.0f;
        fsaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = pe4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                fsaVar.a = i2;
                fsaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    fsaVar.a = documentAttribute.w;
                    fsaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return fsaVar;
    }

    @Override // l95, zc9
    public final void S(dj2 dj2Var, ld9 ld9Var, View view, v4 v4Var) {
        super.S(dj2Var, ld9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        uu2 uu2Var = collectionItemInfo != null ? new uu2(collectionItemInfo) : null;
        if (uu2Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) uu2Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // u86
    public final void y0(ld9 ld9Var, int[] iArr) {
        super.y0(ld9Var, iArr);
        ula ulaVar = this.Y;
        int i = ulaVar.F;
        if (i == 0 || toa.j0(i)) {
            iArr[1] = Math.max(iArr[1], yoa.a(1) << 1);
        } else if (ulaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], ol.M(56.0f) << 1);
        }
    }

    @Override // zc9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
