// default package

import java.io.IOException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class w73 extends IOException {
    public final int a;

    public w73(int i) {
        this.a = i;
    }

    public w73(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public w73(String str, int i) {
        super(str);
        this.a = i;
    }

    public w73(String str, Exception exc, int i) {
        super(str, exc);
        this.a = i;
    }
}
