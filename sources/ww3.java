// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.ui.o;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ww3 implements ActionMode.Callback {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public ww3(czb czbVar) {
        this.a = (byte) 1;
        this.c = czbVar;
        this.b = null;
    }

    public final void b(Menu menu) {
        wi6.D0().y.getLanguage();
        MenuItem findItem = menu.findItem(3);
        if (findItem == null) {
            return;
        }
        findItem.setVisible((((czb) this.c).k0 == null || ((String) this.b) == null || yo9.c0().contains((String) this.b)) ? false : true);
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
        CharSequence r;
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                if (((zw3) obj).I(menuItem.getItemId())) {
                    actionMode.finish();
                    return true;
                }
                try {
                    return ((ActionMode.Callback) this.b).onActionItemClicked(actionMode, menuItem);
                } catch (Exception unused) {
                    return true;
                }
            default:
                czb czbVar = (czb) obj;
                eyb eybVar = czbVar.m0;
                if (czbVar.w()) {
                    int itemId = menuItem.getItemId();
                    if (itemId == 16908321) {
                        if (czbVar.w() && czbVar.a()) {
                            if (!czbVar.B()) {
                                CharSequence q = czbVar.q();
                                if (q != null) {
                                    bm.g(q);
                                }
                            }
                            czbVar.t();
                            czbVar.e(true);
                            uef uefVar = czbVar.D;
                            if (uefVar != null) {
                                uefVar.b();
                            }
                        }
                    } else if (itemId == 16908319) {
                        if (!czbVar.I() && (r = czbVar.r(czbVar.W, false)) != null) {
                            czbVar.u = 0;
                            czbVar.v = r.length();
                            czbVar.t();
                            czbVar.v();
                            bm.r(eybVar);
                            bm.g3(eybVar);
                        }
                    } else if (itemId == 3) {
                        if (czbVar.k0 != null) {
                            String language = wi6.D0().y.getLanguage();
                            wt wtVar = czbVar.k0;
                            CharSequence q2 = czbVar.q();
                            String str = (String) this.b;
                            eyb eybVar2 = new eyb(this, (byte) 2);
                            o oVar = wtVar.a;
                            qgc.N0(oVar.M, oVar.N, str, language, q2, null, eybVar2);
                        }
                        czbVar.t();
                    } else if (itemId == R.id.menu_quote) {
                        if (czbVar.w()) {
                            xyb xybVar = czbVar.W;
                            fc7 messageObject = xybVar instanceof yd2 ? ((yd2) xybVar).getMessageObject() : null;
                            if (messageObject != null && czbVar.q() != null) {
                                czbVar.H(czbVar.u, czbVar.v, messageObject);
                                czbVar.e(true);
                            }
                        }
                        czbVar.t();
                    } else if (itemId == 16908320) {
                        czbVar.C();
                        czbVar.t();
                    } else if (itemId == 16908322) {
                        czbVar.G();
                        czbVar.t();
                    } else {
                        czbVar.e(false);
                    }
                }
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
        switch (this.a) {
            case 0:
                ((zw3) this.c).G();
                return ((ActionMode.Callback) this.b).onCreateActionMode(actionMode, menu);
            default:
                menu.add(0, android.R.id.copy, 0, android.R.string.copy);
                menu.add(0, R.id.menu_quote, 1, wi6.M0(2131746032, null));
                menu.add(0, 3, 2, wi6.M0(2131743433, null));
                menu.add(0, android.R.id.cut, 3, android.R.string.cut);
                menu.add(0, android.R.id.paste, 4, android.R.string.paste);
                menu.add(0, android.R.id.selectAll, 5, android.R.string.selectAll);
                return true;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final void onDestroyActionMode(ActionMode actionMode) {
        switch (this.a) {
            case 0:
                ((zw3) this.c).F();
                ((ActionMode.Callback) this.b).onDestroyActionMode(actionMode);
                break;
        }
    }

    @Override // android.view.ActionMode.Callback
    public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
        Context context;
        ClipboardManager clipboardManager;
        boolean z;
        czb czbVar;
        xyb xybVar;
        switch (this.a) {
            case 0:
                return ((ActionMode.Callback) this.b).onPrepareActionMode(actionMode, menu);
            default:
                MenuItem findItem = menu.findItem(R.id.menu_quote);
                if (findItem != null) {
                    findItem.setVisible(((czb) this.c).d());
                }
                MenuItem findItem2 = menu.findItem(android.R.id.copy);
                if (findItem2 != null) {
                    findItem2.setVisible(((czb) this.c).a());
                }
                MenuItem findItem3 = menu.findItem(android.R.id.selectAll);
                if (findItem3 != null && (xybVar = (czbVar = (czb) this.c).W) != null) {
                    CharSequence r = czbVar.r(xybVar, false);
                    if (!((czb) this.c).a()) {
                        findItem3.setVisible(false);
                    } else if (((czb) this.c).i()) {
                        findItem3.setVisible(true);
                    } else {
                        czb czbVar2 = (czb) this.c;
                        if (czbVar2.Z || (czbVar2.u <= 0 && czbVar2.v >= r.length() - 1)) {
                            findItem3.setVisible(false);
                        } else {
                            findItem3.setVisible(true);
                        }
                    }
                }
                MenuItem findItem4 = menu.findItem(android.R.id.cut);
                if (findItem4 != null) {
                    findItem4.setVisible(((czb) this.c) instanceof vs9);
                }
                MenuItem findItem5 = menu.findItem(android.R.id.paste);
                if (findItem5 != null) {
                    czb czbVar3 = (czb) this.c;
                    if (czbVar3 instanceof vs9) {
                        try {
                            bzb bzbVar = czbVar3.C;
                            context = bzbVar != null ? bzbVar.getContext() : a.b;
                        } catch (Exception unused) {
                        }
                        if (context != null && (clipboardManager = (ClipboardManager) context.getSystemService("clipboard")) != null) {
                            if (clipboardManager.hasPrimaryClip()) {
                                z = true;
                                findItem5.setVisible(z);
                            }
                        }
                    }
                    z = false;
                    findItem5.setVisible(z);
                }
                czb czbVar4 = (czb) this.c;
                if (czbVar4.k0 == null || czbVar4.q() == null) {
                    this.b = null;
                    b(menu);
                } else {
                    f6f.b(((czb) this.c).q().toString(), new oyb(this, menu), new oyb(this, menu), false);
                }
                return true;
        }
    }

    public ww3(zw3 zw3Var, ActionMode.Callback callback) {
        this.a = (byte) 0;
        this.c = zw3Var;
        this.b = callback;
    }

    private final void a(ActionMode actionMode) {
    }
}
