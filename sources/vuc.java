// default package

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vuc extends df4 {
    public final /* synthetic */ byte X;
    public final Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vuc() {
        super(100, false);
        this.X = (byte) 2;
        this.Y = new c6b();
    }

    @Override // df4
    public final c6b B1(int i) {
        switch (this.X) {
            case 2:
                c6b c6bVar = (c6b) this.Y;
                c6bVar.b = 100.0f;
                c6bVar.a = 100.0f;
                return c6bVar;
            default:
                return super.B1(i);
        }
    }

    @Override // ai5, gp9
    public final void S(em2 em2Var, sp9 sp9Var, View view, v4 v4Var) {
        switch (this.X) {
            case 2:
                super.S(em2Var, sp9Var, view, v4Var);
                AccessibilityNodeInfo accessibilityNodeInfo = v4Var.a;
                AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo = accessibilityNodeInfo.getCollectionItemInfo();
                qb5 qb5Var = collectionItemInfo != null ? new qb5(collectionItemInfo) : null;
                if (qb5Var != null) {
                    AccessibilityNodeInfo.CollectionItemInfo collectionItemInfo2 = (AccessibilityNodeInfo.CollectionItemInfo) qb5Var.a;
                    if (collectionItemInfo2.isHeading()) {
                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(collectionItemInfo2.getRowIndex(), collectionItemInfo2.getRowSpan(), collectionItemInfo2.getColumnIndex(), collectionItemInfo2.getColumnSpan(), false));
                        break;
                    }
                }
                break;
            default:
                super.S(em2Var, sp9Var, view, v4Var);
                break;
        }
    }

    @Override // di6
    public final int V0(sp9 sp9Var) {
        byte b = this.X;
        Object obj = this.Y;
        switch (b) {
            case 0:
                if (!((yuc) obj).l3) {
                    break;
                } else {
                    break;
                }
            case 1:
                if (!((yuc) obj).l3) {
                    break;
                } else {
                    break;
                }
        }
        return super.V0(sp9Var);
    }

    @Override // di6
    public final void y0(sp9 sp9Var, int[] iArr) {
        switch (this.X) {
            case 2:
                super.y0(sp9Var, iArr);
                iArr[1] = Math.max(iArr[1], e2b.a(1) << 1);
                break;
            default:
                super.y0(sp9Var, iArr);
                break;
        }
    }

    @Override // gp9
    public final int z() {
        switch (this.X) {
            case 2:
                return 0;
            default:
                return super.z();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vuc(yuc yucVar, int i, byte b) {
        super(i, false);
        this.X = b;
        this.Y = yucVar;
    }
}
