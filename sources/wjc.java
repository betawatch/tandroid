// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wjc extends pa4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new iwa();
    }

    @Override // pa4
    public final iwa B1(int i) {
        switch (this.X) {
            case 2:
                iwa iwaVar = (iwa) this.Y;
                iwaVar.b = 100.0f;
                iwaVar.a = 100.0f;
                return iwaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // bc5, qg9
    public final void S(yj2 yj2Var, ch9 ch9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(yj2Var, ch9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                pv2 pv2Var = collectionItemInfo != null ? new pv2(collectionItemInfo) : null;
                if (pv2Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) pv2Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(yj2Var, ch9Var, view, v4Var);
                break;
        }
    }

    @Override // ob6
    public final int V0(ch9 ch9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((yjc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((yjc) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(ch9Var);
    }

    @Override // ob6
    public final void y0(ch9 ch9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(ch9Var, iArr);
                iArr[1] = Math.max(iArr[1], vsa.a(1) << 1);
                break;
            default:
                super.y0(ch9Var, iArr);
                break;
        }
    }

    @Override // qg9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wjc(yjc yjcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = yjcVar;
    }
}
