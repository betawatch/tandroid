// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zo4 extends ht4 {
    public final /* synthetic */ byte b0;
    public final /* synthetic */ Object c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zo4(byte b, Context context, Object obj) {
        super(context, null);
        this.b0 = b;
        this.c0 = obj;
    }

    @Override // ht4
    public final int getColumnsCount() {
        byte b = this.b0;
        Object obj = this.c0;
        switch (b) {
            case 0:
                return ((np4) obj).s;
            default:
                return ((lp4) obj).d.s;
        }
    }
}
