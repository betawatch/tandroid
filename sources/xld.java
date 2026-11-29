// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xld extends cid {
    public final /* synthetic */ cmd h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xld(cmd cmdVar) {
        super((byte) 0);
        this.h = cmdVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        cmd cmdVar = this.h;
        oaf.a(i, cmdVar.r ? 1 : 0);
        Object[] objArr = cmdVar.n;
        int i2 = i << 1;
        Object obj = objArr[i2];
        obj.getClass();
        Object obj2 = objArr[i2 + 1];
        obj2.getClass();
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.h.r ? 1 : 0;
    }
}
