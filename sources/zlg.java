// default package

import j$.util.Objects;
import java.util.AbstractMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zlg extends jkg {
    public final /* synthetic */ dmg r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zlg(dmg dmgVar) {
        super((byte) 2);
        this.r = dmgVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        dmg dmgVar = this.r;
        imi.a(i, dmgVar.w);
        Object[] objArr = dmgVar.s;
        int i2 = i << 1;
        Object obj = objArr[i2];
        Objects.requireNonNull(obj);
        Object obj2 = objArr[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.r.w;
    }
}
