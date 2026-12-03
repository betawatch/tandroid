// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class xla extends s94 {
    public final gsa X;
    public final /* synthetic */ wla Y;
    public final /* synthetic */ uoa Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xla(uoa uoaVar, wla wlaVar) {
        super(100, false);
        this.Z = uoaVar;
        this.Y = wlaVar;
        this.X = new gsa();
    }

    @Override // s94
    public final gsa B1(int i) {
        int i2;
        int i3;
        sc9 adapter = this.Y.h.getAdapter();
        uoa uoaVar = this.Z;
        joa[] joaVarArr = uoaVar.w1;
        TLRPC.Document F0 = (adapter != uoaVar.R || joaVarArr[5].a.isEmpty()) ? null : ((u87) joaVarArr[5].a.get(i)).F0();
        gsa gsaVar = this.X;
        gsaVar.b = 100.0f;
        gsaVar.a = 100.0f;
        if (F0 != null) {
            TLRPC.PhotoSize x = qe4.x(F0.thumbs, 90, false, null, false);
            if (x != null && (i2 = x.w) != 0 && (i3 = x.h) != 0) {
                gsaVar.a = i2;
                gsaVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = F0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    gsaVar.a = documentAttribute.w;
                    gsaVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return gsaVar;
    }

    @Override // n95, ad9
    public final void S(ej2 ej2Var, md9 md9Var, View view, v4 v4Var) {
        super.S(ej2Var, md9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        vu2 vu2Var = collectionItemInfo != null ? new vu2(collectionItemInfo) : null;
        if (vu2Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) vu2Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // w86
    public final void y0(md9 md9Var, int[] iArr) {
        super.y0(md9Var, iArr);
        wla wlaVar = this.Y;
        int i = wlaVar.F;
        if (i == 0 || uoa.m0(i)) {
            iArr[1] = Math.max(iArr[1], zoa.a(1) << 1);
        } else if (wlaVar.F == 1) {
            iArr[1] = Math.max(iArr[1], pl.M(56.0f) << 1);
        }
    }

    @Override // ad9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.R) {
            return 0;
        }
        return A();
    }
}
