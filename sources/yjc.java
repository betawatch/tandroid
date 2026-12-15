// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yjc extends pa4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yjc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new kwa();
    }

    @Override // pa4
    public final kwa B1(int i) {
        switch (this.X) {
            case 2:
                kwa kwaVar = (kwa) this.Y;
                kwaVar.b = 100.0f;
                kwaVar.a = 100.0f;
                return kwaVar;
            default:
                return super.B1(i);
        }
    }

    @Override // dc5, sg9
    public final void S(yj2 yj2Var, eh9 eh9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(yj2Var, eh9Var, view, v4Var);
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
                super.S(yj2Var, eh9Var, view, v4Var);
                break;
        }
    }

    @Override // qb6
    public final int V0(eh9 eh9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((akc) obj).j3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((akc) obj).j3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(eh9Var);
    }

    @Override // qb6
    public final void y0(eh9 eh9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(eh9Var, iArr);
                iArr[1] = Math.max(iArr[1], xsa.a(1) << 1);
                break;
            default:
                super.y0(eh9Var, iArr);
                break;
        }
    }

    @Override // sg9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yjc(akc akcVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = akcVar;
    }
}
