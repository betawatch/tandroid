// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xge extends dfe {
    public final /* synthetic */ dhe r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xge(dhe dheVar) {
        super((byte) 5);
        this.r = dheVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        dhe dheVar = this.r;
        ddf.a(i, dheVar.x);
        Object[] objArr = dheVar.w;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.x;
    }
}
