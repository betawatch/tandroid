// default package

import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vr0 extends ur0 {
    public final TL_keyboard.KeyboardInlineButton a;

    public vr0(TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        this.a = keyboardInlineButton;
    }

    @Override // ur0
    public final int a() {
        h9c h9cVar = this.a.style;
        if (h9cVar == null) {
            return 1;
        }
        if (h9cVar.bg_success) {
            return 3;
        }
        if (h9cVar.bg_danger) {
            return 4;
        }
        return h9cVar.bg_primary ? 2 : 1;
    }

    @Override // ur0
    public final long b() {
        h9c h9cVar = this.a.style;
        if (h9cVar != null) {
            return h9cVar.icon;
        }
        return 0L;
    }

    @Override // ur0
    public final String d() {
        return this.a.text;
    }
}
