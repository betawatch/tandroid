// default package

import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y84 extends es9 {
    public final HashMap e = new HashMap();

    @Override // es9
    public final bs9 c(Object obj) {
        return (bs9) this.e.get(obj);
    }

    @Override // es9
    public final Object g(Object obj) {
        Object g = super.g(obj);
        this.e.remove(obj);
        return g;
    }
}
