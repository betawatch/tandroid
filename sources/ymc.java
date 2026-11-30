// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ymc extends lq8 {
    public final /* synthetic */ enc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ymc(enc encVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = encVar;
    }

    @Override // lq8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        enc encVar = this.W;
        encVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], encVar.Z.getMeasuredWidth()};
    }
}
