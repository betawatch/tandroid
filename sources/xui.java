// default package

import java.util.AbstractMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xui extends hsi {
    public final /* synthetic */ rig h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xui(rig rigVar) {
        super((byte) 3);
        this.h = rigVar;
    }

    @Override // java.util.List
    public final /* synthetic */ Object get(int i) {
        rig rigVar = this.h;
        vmi.a(i, rigVar.r ? 1 : 0);
        int i2 = i << 1;
        Object[] objArr = rigVar.n;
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
