// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zde extends we4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zde() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new v5b();
    }

    @Override // we4
    public final v5b B1(int i) {
        switch (this.X) {
            case 2:
                v5b v5bVar = (v5b) this.Y;
                v5bVar.b = 100.0f;
                v5bVar.a = 100.0f;
                return v5bVar;
            default:
                return super.B1(i);
        }
    }

    @Override // rh5, ap9
    public final void S(vl2 vl2Var, mp9 mp9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(vl2Var, mp9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                kb5 kb5Var = collectionItemInfo != null ? new kb5(collectionItemInfo) : null;
                if (kb5Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) kb5Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(vl2Var, mp9Var, view, v4Var);
                break;
        }
    }

    @Override // xh6
    public final int V0(mp9 mp9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((cee) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((cee) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(mp9Var);
    }

    @Override // xh6
    public final void y0(mp9 mp9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(mp9Var, iArr);
                iArr[1] = Math.max(iArr[1], w1b.a(1) << 1);
                break;
            default:
                super.y0(mp9Var, iArr);
                break;
        }
    }

    @Override // ap9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zde(cee ceeVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = ceeVar;
    }
}
