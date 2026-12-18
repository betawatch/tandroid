// default package

import android.util.SparseIntArray;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x5c extends sf7 {
    public final /* synthetic */ byte U;
    public final /* synthetic */ Object V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x5c(boolean z, SparseIntArray sparseIntArray, byte b) {
        super(2, z, false, null);
        this.U = b;
        this.V = sparseIntArray;
    }

    @Override // sf7
    public final int h(int i) {
        byte b = this.U;
        Object obj = this.V;
        switch (b) {
            case 0:
                SparseIntArray sparseIntArray = (SparseIntArray) obj;
                int indexOfKey = sparseIntArray.indexOfKey(i);
                return indexOfKey > 0 ? sparseIntArray.valueAt(indexOfKey) : j6c.Zl[i];
            case 1:
                return ((SparseIntArray) obj).get(i);
            default:
                return super.h(i);
        }
    }

    @Override // sf7
    public final int j(int i) {
        byte b = this.U;
        Object obj = this.V;
        switch (b) {
            case 0:
                return ((SparseIntArray) obj).get(i);
            case 1:
                return ((SparseIntArray) obj).get(i);
            default:
                return super.j(i);
        }
    }

    @Override // sf7
    public final void p(int i, int i2, int i3) {
        switch (this.U) {
            case 2:
                if (!((f9c) this.V).i2) {
                    super.p(i, i2, i3);
                    break;
                }
                break;
            default:
                super.p(i, i2, i3);
                break;
        }
    }

    @Override // sf7
    public final void q(int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2) {
        switch (this.U) {
            case 2:
                if (!((f9c) this.V).i2) {
                    super.q(i, i2, i3, i4, i5, i6, z, z2);
                    break;
                }
                break;
            default:
                super.q(i, i2, i3, i4, i5, i6, z, z2);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5c(f9c f9cVar, int i, boolean z) {
        super(i, true, z, null);
        this.U = (byte) 2;
        this.V = f9cVar;
    }
}
