// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class v9 implements my8, p1a {
    public final Object a;

    public /* synthetic */ v9(Object obj) {
        this.a = obj;
    }

    public static v9 a(Object obj) {
        if (obj != null) {
            return new v9(obj);
        }
        tag.j("instance cannot be null");
        return null;
    }

    @Override // ny8
    public final Object get() {
        return this.a;
    }
}
