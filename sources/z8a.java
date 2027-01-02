// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z8a {
    public final f9a a;
    public final ft b;

    public z8a(f9a f9aVar, ft ftVar) {
        this.a = f9aVar;
        this.b = ftVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z8a)) {
            return false;
        }
        z8a z8aVar = (z8a) obj;
        return this.a.equals(z8aVar.a) && this.b.equals(z8aVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() + (x44.b.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "SessionEvent(eventType=" + x44.b + ", sessionData=" + this.a + ", applicationInfo=" + this.b + ')';
    }
}
