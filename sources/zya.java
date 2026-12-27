// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zya extends we4 {
    public final v5b X;
    public final /* synthetic */ yya Y;
    public final /* synthetic */ s1b Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zya(s1b s1bVar, yya yyaVar) {
        super(100, false);
        this.Z = s1bVar;
        this.Y = yyaVar;
        this.X = new v5b();
    }

    @Override // we4
    public final v5b B1(int i) {
        int i2;
        int i3;
        to9 adapter = this.Y.h.getAdapter();
        s1b s1bVar = this.Z;
        h1b[] h1bVarArr = s1bVar.i1;
        TLRPC.Document I0 = (adapter != s1bVar.H || h1bVarArr[5].a.isEmpty()) ? null : ((vh7) h1bVarArr[5].a.get(i)).I0();
        v5b v5bVar = this.X;
        v5bVar.b = 100.0f;
        v5bVar.a = 100.0f;
        if (I0 != null) {
            TLRPC.PhotoSize y = hk4.y(I0.thumbs, 90, false, null, false);
            if (y != null && (i2 = y.w) != 0 && (i3 = y.h) != 0) {
                v5bVar.a = i2;
                v5bVar.b = i3;
            }
            ArrayList<TLRPC.DocumentAttribute> arrayList = I0.attributes;
            for (int i4 = 0; i4 < arrayList.size(); i4++) {
                TLRPC.DocumentAttribute documentAttribute = arrayList.get(i4);
                if ((documentAttribute instanceof TLRPC.TL_documentAttributeImageSize) || (documentAttribute instanceof TLRPC.TL_documentAttributeVideo)) {
                    v5bVar.a = documentAttribute.w;
                    v5bVar.b = documentAttribute.h;
                    break;
                }
            }
        }
        return v5bVar;
    }

    @Override // rh5, ap9
    public final void S(vl2 vl2Var, mp9 mp9Var, View view, v4 v4Var) {
        super.S(vl2Var, mp9Var, view, v4Var);
        AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
        AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
        kb5 kb5Var = collectionItemInfo != null ? new kb5(collectionItemInfo) : null;
        if (kb5Var != null) {
            AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) kb5Var.a;
            if (collectionItemInfo2.isHeading()) {
                accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
            }
        }
    }

    @Override // xh6
    public final void y0(mp9 mp9Var, int[] iArr) {
        super.y0(mp9Var, iArr);
        yya yyaVar = this.Y;
        int i = yyaVar.y;
        if (i == 0 || s1b.m0(i)) {
            iArr[1] = Math.max(iArr[1], w1b.a(1) << 1);
        } else if (yyaVar.y == 1) {
            iArr[1] = Math.max(iArr[1], an.M(56.0f) << 1);
        }
    }

    @Override // ap9
    public final int z() {
        if (this.Y.h.getAdapter() != this.Z.H) {
            return 0;
        }
        return A();
    }
}
